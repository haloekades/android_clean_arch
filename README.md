# Quran App

A modern Quran application built with **Kotlin**, **Jetpack Compose**, and **MVVM Clean Architecture**.  
The app supports **Room Database** for offline access and provides **search functionality** for Surahs.

---

## Features

- **List of Surahs** with details (name, number of ayahs, etc.)
- **Search functionality** to find Surahs easily
- **MVVM Clean Architecture**
  - Domain layer (use cases, entities)
  - Data layer (repositories, Room, Retrofit)
  - Presentation layer (ViewModels, UI with Jetpack Compose)
- **Offline storage** using Room Database
- **Remote API support** with Retrofit & OkHttp
- **Dependency Injection** with Hilt

---

## Tech Stack

- **Kotlin**
- **Jetpack Compose** for UI
- **Hilt** for dependency injection
- **Room** for local persistence
- **Retrofit & OkHttp** for API calls
- **MVVM Clean Architecture**
- **Coroutines & Flow** for async programming

---

## Project Structure

```
├── data
│   ├── local (Room database, DAO, entities)
│   ├── remote (Retrofit services, DTOs)
│   └── repository (Repository implementation)
├── domain
│   ├── model (Entities)
│   ├── repository (Interfaces)
│   └── usecase (Business logic)
├── presentation
│   ├── surah_list (UI + ViewModel)
│   └── surah_detail (UI + ViewModel)
└── di (Hilt modules)
```

---

## ⚙️ Setup

1. Clone this repository:
   ```bash
   git clone https://github.com/haloekades/android_clean_arch.git
   cd android_clean_arch
   ```

2. Open the project in **Android Studio** (latest version recommended).

3. Sync Gradle dependencies.

4. Run the app on an **Android emulator** or **physical device**.

---
