/*
 * Copyright 2024 SKaiNET contributors. All Rights Reserved.
 * Use of this source code is governed by the MIT license.
 */

package sk.ainet.vision.transform

import sk.ainet.context.DirectCpuExecutionContext
import java.awt.Color
import java.awt.image.BufferedImage
import kotlin.math.abs
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * The presets run end to end. They need [ImageNet], [MNISTNorm] and [CIFAR10Norm], which this module has to define
 * itself: the engine had them until 0.68.0 and has not since.
 */
class PresetsJvmTest {

    private val ctx = DirectCpuExecutionContext()

    private fun image(width: Int, height: Int, color: Color): BufferedImage {
        val image = BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB)
        val g = image.createGraphics()
        g.color = color
        g.fillRect(0, 0, width, height)
        g.dispose()
        return image
    }

    @Test
    fun `the ImageNet preset gives a normalized 224 by 224 tensor`() {
        val out = imageNetPreprocessing(ctx).apply(image(300, 280, Color.WHITE))

        assertEquals(listOf(1, 3, 224, 224), out.shape.dimensions.toList())
        // A white pixel is 1 after rescaling, so each channel is (1 - mean) / std.
        for (c in 0 until 3) {
            val expected = (1f - ImageNet.mean[c]) / ImageNet.std[c]
            val actual = out.data[0, c, 100, 100]
            assertTrue(abs(actual - expected) < 2e-2f, "channel $c: expected $expected, got $actual")
        }
    }

    @Test
    fun `the MNIST preset gives one normalized channel`() {
        val out = mnistPreprocessing(ctx).apply(image(40, 40, Color.BLACK))

        assertEquals(listOf(1, 1, 28, 28), out.shape.dimensions.toList())
        val expected = (0f - MNISTNorm.mean[0]) / MNISTNorm.std[0]
        assertTrue(abs(out.data[0, 0, 14, 14] - expected) < 2e-2f, "expected $expected, got ${out.data[0, 0, 14, 14]}")
    }

    @Test
    fun `the CIFAR-10 preset gives a normalized 32 by 32 tensor`() {
        val out = cifar10Preprocessing(ctx).apply(image(64, 48, Color.WHITE))

        assertEquals(listOf(1, 3, 32, 32), out.shape.dimensions.toList())
        for (c in 0 until 3) {
            val expected = (1f - CIFAR10Norm.mean[c]) / CIFAR10Norm.std[c]
            assertTrue(abs(out.data[0, c, 16, 16] - expected) < 2e-2f, "channel $c: expected $expected")
        }
    }

    @Test
    fun `the statistics have one value per channel`() {
        assertEquals(3, ImageNet.mean.size); assertEquals(3, ImageNet.std.size)
        assertEquals(3, CIFAR10Norm.mean.size); assertEquals(3, CIFAR10Norm.std.size)
        assertEquals(1, MNISTNorm.mean.size); assertEquals(1, MNISTNorm.std.size)
    }
}
