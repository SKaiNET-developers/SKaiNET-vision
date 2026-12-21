# Changelog

All notable changes to SKaiNET-vision are documented here. The format follows
[Keep a Changelog](https://keepachangelog.com/en/1.1.0/) and the project uses
[Semantic Versioning](https://semver.org/).

## [Unreleased]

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
