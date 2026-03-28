# Scratch Card App

Android app that simulates a scratch card experience — scratch to reveal a code and activate it via a remote API.

## Features

- **Home** — overview of scratch card state
- **Scratch** — reveal a hidden code
- **Activation** — activate the scratched code through an API call

## Architecture

Clean Architecture with three modules:

- **domain** — models, repository interfaces, use cases
- **data** — repository implementation, Retrofit API service
- **app** — UI (Jetpack Compose), ViewModels, navigation, DI setup

## Tech Stack

| Category | Technology |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose, Material 3 |
| Navigation | Navigation Compose |
| DI | Koin |
| Networking | Retrofit, OkHttp, Gson |
| Async | Kotlin Coroutines |
| Testing | JUnit, MockK, Coroutines Test |
| Build | Gradle (Kotlin DSL), Version Catalog |

## Requirements

- Android Studio Hedgehog+
- Min SDK 30 (Android 11)
- Target SDK 35

