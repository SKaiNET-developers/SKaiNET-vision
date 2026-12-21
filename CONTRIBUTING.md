# Contribution Guide

SKaiNET-vision is part of the SKaiNET project and follows the contribution rules of the
[SKaiNET engine repository](https://github.com/SKaiNET-developers/SKaiNET/blob/develop/CONTRIBUTING.md).
This page states what is specific to this repository.

## Branches and pull requests

The branching model is Gitflow, described in [GITFLOW.adoc](GITFLOW.adoc).

- Branch from `develop` and open the pull request against `develop`.
- Keep a change small and focused, and add an entry under `[Unreleased]` in
  [CHANGELOG.md](CHANGELOG.md) when it changes behavior or public API.
- A pull request needs a green build (`Build`, `Verify published POMs`, `Docs`).

## What belongs here

- Image input and output, image transforms, image metadata, and vision helpers such as
  bounding boxes and letterbox geometry.
- Image steps extend the general transform pipeline of the engine (`skainet-data-transform`).
  They are extension functions on `Transform`, not a second pipeline.

What does not belong here:

- Code that needs SKaiNET-transformers. This library depends on the SKaiNET engine only. A
  feature that needs both a language model and vision lives in a layer above both, for example
  in SKaiNET-cartridge-blueprints.
- General tensor operations. Those go to the engine.

## Building and testing

```
./gradlew build                  # all targets and tests
./gradlew jvmTest                # JVM tests only
./gradlew :vision-transform:jvmTest
```

The build needs JDK 25 and an Android SDK. Apple targets compile on macOS only.

- Tests use `kotlin.test`. Put platform-independent tests in `commonTest`.
- Public API uses Kotlin's explicit API mode: every public declaration states its visibility
  and has KDoc.
- An expected value that has a reference implementation (for example a resize kernel) is
  compared against that reference, not computed by hand.

## Documentation

The documentation is an Antora site under `docs/`. See `docs/.docker/README.md` for how to
build it locally. Pages for users go under `docs/modules/ROOT/pages/`.

## Larger changes

Changes to public API shape, module layout or compatibility policy follow the SKEEP process of
the engine repository. Open an issue first.

## Conduct and security

See [CODE_OF_CONDUCT.md](CODE_OF_CONDUCT.md) and [SECURITY.md](SECURITY.md).
