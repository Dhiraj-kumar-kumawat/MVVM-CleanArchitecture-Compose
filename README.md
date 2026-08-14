# DCom Product Catalog

A modern Android app that fetches and displays a product catalog from the DummyJSON API using Kotlin, Jetpack Compose, Hilt, Retrofit, and a clean architecture setup.

## Overview

This project demonstrates a simple but scalable Android app structure:

- Jetpack Compose UI
- MVVM + Use Cases
- Repository pattern
- Dependency Injection with Hilt
- Retrofit for API communication
- State handling for loading, success, and error states

## Features

- Product list screen
- Loading indicator while fetching data
- Error state handling
- Clean architecture separation between data, domain, and presentation layers
- Material 3-based UI

## Tech Stack

- Kotlin
- Android Jetpack Compose
- Hilt
- Retrofit
- Gson
- Coroutines
- Material 3

## Project Structure

```text
app/
├── src/
│   ├── main/
│   │   ├── java/com/dcom/testproject/
│   │   │   ├── common/
│   │   │   ├── data/
│   │   │   ├── di/
│   │   │   ├── domain/
│   │   │   └── presentation/
│   │   └── AndroidManifest.xml
│   └── test/
├── build.gradle.kts
└── proguard-rules.pro
```

## Prerequisites

- Android Studio Hedgehog or newer
- JDK 11+
- Android SDK 24+

## Setup

1. Clone the repository
2. Open the project in Android Studio
3. Sync Gradle files
4. Run the app on an emulator or physical device

## API Source

This app uses the DummyJSON API:

- Base URL: https://dummyjson.com/
- Endpoint: /products

