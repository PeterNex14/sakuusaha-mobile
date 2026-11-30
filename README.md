# SakuUsaha Mobile (Native Android POS)

Independent Native Android application built with **Kotlin**, **Jetpack Compose**, **Room (SQLite)**, and **WorkManager** for local-first offline POS operations.

> Product PRD, OpenSpec plans, and `contracts/openapi.yaml` live in the planning hub repo: [`PeterNex14/sakuusaha`](https://github.com/PeterNex14/sakuusaha).

## Requirements
- JDK 17+
- Android SDK (`compileSdk 35`, `minSdk 26`)

## Local Commands
```bash
./gradlew testDebugUnitTest
./gradlew assembleDebug
```

## Workflow & Releases
- Standard GitHub Flow: short-lived feature branch → PR to `main`.
- Releases: clean Semantic Versioning via GitHub Releases (`v0.1.0`, `v0.2.0`, `v1.0.0`), where compiled `.apk` files can be attached directly.
