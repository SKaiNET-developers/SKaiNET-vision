/*
 * Copyright 2024 SKaiNET contributors. All Rights Reserved.
 * Use of this source code is governed by the MIT license.
 */

package sk.ainet.vision.transform

/**
 * ImageNet normalization statistics.
 *
 * These values are commonly used for models trained on ImageNet.
 * The mean and std are computed over the ImageNet training set.
 *
 * Usage:
 * ```kotlin
 * pipeline.normalize(ctx, ImageNet.mean, ImageNet.std)
 * ```
 */
public object ImageNet {
    /** Per-channel mean values (RGB order) */
    public val mean: FloatArray = floatArrayOf(0.485f, 0.456f, 0.406f)

    /** Per-channel standard deviation values (RGB order) */
    public val std: FloatArray = floatArrayOf(0.229f, 0.224f, 0.225f)
}

/**
 * CIFAR-10 normalization statistics.
 */
public object CIFAR10Norm {
    /** Per-channel mean values (RGB order) */
    public val mean: FloatArray = floatArrayOf(0.4914f, 0.4822f, 0.4465f)

    /** Per-channel standard deviation values (RGB order) */
    public val std: FloatArray = floatArrayOf(0.2470f, 0.2435f, 0.2616f)
}

/**
 * MNIST normalization statistics (grayscale).
 */
public object MNISTNorm {
    /** Mean value for MNIST */
    public val mean: FloatArray = floatArrayOf(0.1307f)

    /** Standard deviation for MNIST */
    public val std: FloatArray = floatArrayOf(0.3081f)
}
