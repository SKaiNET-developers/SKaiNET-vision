# Changelog

All notable changes to SKaiNET-vision are documented here. The format follows
[Keep a Changelog](https://keepachangelog.com/en/1.1.0/) and the project uses
[Semantic Versioning](https://semver.org/).

## [Unreleased]

## [0.1.2] - 2026-12-24

Built against engine 0.70.0. Use this version with engine 0.70.0 or later. No change in this library's own code.

### Changed

- **Built against engine 0.70.0** (was 0.69.0)
  ([#13](https://github.com/SKaiNET-developers/SKaiNET-vision/issues/13)). Engine 0.70.0 renames the execution
  contexts and takes the operations off the tensor. The sources of this library needed no change, and its public
  API is the same. Tests, the grayscale sample and the getting-started page use the new engine names:
  `CpuExecutionContext` for `DirectCpuExecutionContext`, and `DataTensor` for `VoidOpsTensor`. Code of your own
  that computes with tensors follows the migration tables in the engine changelog for 0.70.0.

## [0.1.1] - 2026-12-23

Built against engine 0.69.0, the first engine release without the image classes. Use this version with engine
0.69.0 or later: 0.1.0 takes three constants from the engine that 0.69.0 no longer has. The presets work for the
first time.

### Changed

- **Built against engine 0.69.0** (was 0.68.0). Engine 0.69.0 no longer contains the image classes, so the old
  and the new classes can no longer be on one classpath with it; the migration page names 0.68.0 as the last
  engine version that has them.

### Fixed

- **`ImageNet`, `CIFAR10Norm` and `MNISTNorm` are defined here** (`vision-transform`): 0.1.0 named them in its
  changelog but took them from the engine's `sk.ainet.data.transform`, which has them only up to 0.68.0. With engine
  0.69.0 this library did not compile, and the presets of 0.1.0 can not find them. The constants are now in `sk.ainet.vision.transform`; code that
  imported them from `sk.ainet.data.transform` changes the import.
- **The presets run** (`vision-transform`): `imageNetPreprocessing`, `cifar10Preprocessing` and `mnistPreprocessing`
  threw `Number of channels (224) must match mean/std length (3)`, because they normalized along the last axis of a
  tensor `[N, C, H, W]`. They now pass `channelAxis = 1`. The example in the README and on the docs homepage had
  the same error. The presets had no test; `PresetsJvmTest` runs all three.
- **`mnistPreprocessing` gives one channel** (`vision-transform`): `[1, 1, 28, 28]`, the mean of the three color
  channels, where it would have given three channels to a one-value statistic.

## [0.1.0] - 2026-12-21

First release. The code is the image code of the SKaiNET engine, moved here; it is built against
engine 0.68.0.

### Added

- **Image code imported from the SKaiNET engine with its history**
  ([SKaiNET #1747](https://github.com/SKaiNET-developers/SKaiNET/issues/1747)), from engine
  `develop` at `96f6244b`, as three modules built against engine 0.68.0:
  - `vision-image` (was `skainet-io-image`): `PlatformBitmapImage` and the conversion between
    images and tensors.
  - `vision-transform` (was the image part of `skainet-data-transform`): `resize`, `crop`,
    `centerCrop`, `rotate`, `pad`, `toTensor`, the presets `imageNetPreprocessing`,
    `mnistPreprocessing`, `cifar10Preprocessing` and the constants `ImageNet`, `CIFAR10Norm`,
    `MNISTNorm`. The steps extend the engine's `Transform` pipeline.
  - `vision-media` (was the image part of `skainet-data-media`): `Image`, `ImageLayout`,
    `ColorSpace`, `BoundingBox`, `Letterbox`.
  - `samples/grayscale-cli` (was `skainet-apps/skainet-grayscale-cli`).

### Changed

- **Packages are renamed** so that the classes can be used next to engine 0.68.0, which still
  contains the old ones: `sk.ainet.io.image` → `sk.ainet.vision.image`,
  `sk.ainet.app.notebook.tools` → `sk.ainet.vision.image.tools`, image classes of
  `sk.ainet.data.transform` → `sk.ainet.vision.transform`, image classes of
  `sk.ainet.data.media` → `sk.ainet.vision.media`. Class and function names are unchanged.
- Source file headers named the Apache 2.0 license by mistake; they now name the MIT license,
  which is the license of the engine repository and of this one.
