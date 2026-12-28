# WReader

WReader is a free, open-source Android reader for manga, manhwa, manhua, webtoons, and locally stored comics.

This project is based on the TachiyomiJ2K codebase and its upstream open-source work. It is being customized under the WReader name while retaining the existing reader, library, download, backup, and extension architecture wherever compatible.

> **Development status:** WReader is under active customization. Builds, device behavior, and third-party extension compatibility must be verified before a release is described as stable.

## Project goals

- Native Android reading experience.
- Online sources through compatible third-party extensions.
- Local library organization, reading history, and progress.
- Vertical webtoon and horizontal page-reading modes.
- Downloads and offline reading where the source and applicable rights permit it.
- Repository management and extension updates.
- Backup and restore.
- A distinct WReader identity and user interface.

## Extension repositories

WReader retains the upstream extension repository architecture. Repository formats and individual extensions must be tested against the WReader build; compatibility is not guaranteed merely because an extension works in another reader.

The Keiyoushi repository index commonly used for testing is:

`https://github.com/keiyoushi/extensions/raw/repo/index.pb`

Repository setup and extension availability may change. Only access and read content that you are authorized to use. Third-party extensions are independently maintained and should be treated as untrusted software; install only extensions and repositories you trust.

## Building

The Android project uses Gradle and the Android Gradle Plugin. The minimum Android SDK level is defined in `buildSrc`; the current project configuration requires Android 8.0 (API 26) or later.

A GitHub Actions workflow is being added to build a debug APK and publish it as a downloadable workflow artifact. A successful CI build and installation test are required before calling a build verified.

## Upstream and licensing

WReader is derived from the open-source TachiyomiJ2K project, which in turn builds on earlier Tachiyomi/Mihon ecosystem work. Original copyright notices and applicable license terms are retained in the source tree.

This repository is distributed under the Apache License 2.0. See [LICENSE](LICENSE) for the full license text and preserve applicable notices when redistributing.

WReader is an independent community project and is not affiliated with Mihon, Tachiyomi, Keiyoushi, or third-party content providers.

The CI workflow builds the `DevDebug` variant on pushes to development branches. Its APK artifact is published only when the build completes successfully.
