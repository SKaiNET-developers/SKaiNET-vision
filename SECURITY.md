# Security Policy

## Reporting a vulnerability

Please report security vulnerabilities **privately** — do not open a public issue,
pull request, or discussion for a suspected vulnerability.

Use GitHub's private vulnerability reporting:

1. Go to the repository's **Security** tab.
2. Click **Report a vulnerability**.
3. Describe the issue, the affected component/version, and a reproduction if possible.

This opens a private advisory visible only to the maintainers. We will acknowledge
the report, investigate, and coordinate a fix and disclosure with you. Please give us
reasonable time to address the issue before any public disclosure.

If you are unable to use private reporting, contact a maintainer listed in the
repository metadata and request a private channel before sharing details.

## Supported versions

SKaiNET-vision is pre-1.0 and evolving quickly. Security fixes are applied to the
**latest release** and the **`develop`** branch. Older versions are not maintained;
please upgrade to the latest version before reporting.

## Scope

In scope:

- The libraries published from this repository.
- Memory-safety and parsing issues when an image or a tensor from an untrusted source is
  converted or transformed.

Out of scope:

- Vulnerabilities in third-party dependencies: report those upstream (we will still
  bump the dependency once a fix is available).
- Vulnerabilities in the SKaiNET engine: report those in the
  [engine repository](https://github.com/SKaiNET-developers/SKaiNET/security).
- Image decoding by the platform (`ImageIO`, `BitmapFactory`, `NSImage`): report those to
  the platform vendor.

## Handling dependency CVEs

Dependabot flags advisories against this repository's Maven and npm dependency graphs. A
transitive npm dependency of a Kotlin/JS or Kotlin/Wasm target is pinned with the
`sk.ainet.npm-pins` plugin, as in the engine repository.
