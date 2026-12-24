[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)
[![Maven Central](https://img.shields.io/maven-central/v/sk.ainet.vision/vision-image.svg)](https://central.sonatype.com/artifact/sk.ainet.vision/vision-image)

# SKaiNET-vision

Image input, image transforms and image metadata for [SKaiNET](https://github.com/SKaiNET-developers/SKaiNET).

The SKaiNET engine holds no use-case code. Image code lives here, in the same way as audio code
lives in [SKaiNET-audio](https://github.com/SKaiNET-developers/SKaiNET-audio). The image steps
are an extension of the engine's general transform pipeline, not a pipeline of their own:

```kotlin
val input = pipeline<PlatformBitmapImage>()   // engine: skainet-data-transform
    .resize(256, 256)                          // vision-transform
    .centerCrop(224)                           // vision-transform
    .toTensor(ctx)                             // vision-transform
    .rescale(ctx, 255f)                        // engine
    .normalize(ctx, ImageNet.mean, ImageNet.std, channelAxis = 1)
    .apply(image)
```

## Modules

| Module | Package | What it is |
|---|---|---|
| `vision-image` | `sk.ainet.vision.image` | `PlatformBitmapImage` (`Bitmap` on Android, `BufferedImage` on the JVM, `NSImage` on macOS, packed RGBA elsewhere) and conversion between images and tensors. |
| `vision-transform` | `sk.ainet.vision.transform` | Image steps for the engine's `Transform` pipeline: `resize`, `crop`, `centerCrop`, `rotate`, `pad`, `toTensor`; presets for ImageNet, MNIST and CIFAR-10. |
| `vision-media` | `sk.ainet.vision.media` | Image metadata for tensors: `Image`, `ImageLayout`, `ColorSpace`, `BoundingBox`, `Letterbox`. |
| `samples/grayscale-cli` | | Converts a picture to grayscale with a 1×1 convolution. Not published. |

## Using the published artifacts

The modules publish to Maven Central under the `sk.ainet.vision` group, artifact ID = module name:

```kotlin
dependencies {
    implementation("sk.ainet.vision:vision-transform:0.1.2")   // pulls vision-image transitively
    implementation("sk.ainet.vision:vision-media:0.1.2")
}
```

The code was imported from the SKaiNET engine (engine `develop` at `96f6244b`, see
[SKaiNET #1747](https://github.com/SKaiNET-developers/SKaiNET/issues/1747)) and is built against
engine 0.70.0.

Known limitation: `Interpolation.BICUBIC` uses bilinear sampling on the targets that store
packed RGBA (iOS, Linux, JS, Wasm).

## Migrating from the engine modules

| Engine 0.68.0 | SKaiNET-vision |
|---|---|
| `sk.ainet.core:skainet-io-image`, package `sk.ainet.io.image` | `vision-image`, package `sk.ainet.vision.image` |
| image classes of `skainet-data-transform`, package `sk.ainet.data.transform` | `vision-transform`, package `sk.ainet.vision.transform` |
| image classes of `skainet-data-media`, package `sk.ainet.data.media` | `vision-media`, package `sk.ainet.vision.media` |

Class and function names are unchanged. `Transform`, `pipeline()` and the tensor steps
(`normalize`, `rescale`, …) stay in the engine's `skainet-data-transform`.

## Dependency rule

SKaiNET-vision depends on the SKaiNET engine only, never on SKaiNET-transformers. Code that needs
both a language model and vision lives above both, for example in SKaiNET-cartridge-blueprints.

## Building

```
./gradlew build          # or :vision-transform:jvmTest etc.
```

Target declarations, Android setup and npm pinning come from the
[SKaiNET-build-logic](https://github.com/SKaiNET-developers/SKaiNET-build-logic) convention
plugins; a module's `gradle.properties` (`skainet.targets=...`) lists its targets.

## Documentation, contributing, releases

- Documentation: the Antora site under [`docs/`](docs).
- Contributing: [CONTRIBUTING.md](CONTRIBUTING.md), branching in [GITFLOW.adoc](GITFLOW.adoc).
- Releases: tag-triggered publish to Maven Central, as in the engine repository
  (`.github/workflows/publish.yml`).

## License

MIT, see [LICENSE](LICENSE).
