# Jetpack Compose Project Demo

A modern Android application demonstrating **Jetpack Compose, Clean Architecture, and MVI/MVVM architectural patterns**. The project focuses on scalable application design, reactive UI state management, modular code organization, and modern Android development practices.

## 🏗️ Architecture Overview

The application follows **Clean Architecture**, separating responsibilities into presentation, domain, and data layers. This separation improves maintainability, testability, reusability, and scalability.

### Project Structure

```text
com.api.december20/
├── data/
│   ├── remote/               # API services and network data sources
│   ├── repository/           # Repository implementations
│   └── model/                # Data models and DTOs
│
├── domain/
│   ├── model/                # Domain models
│   ├── repository/           # Repository interfaces
│   └── usecase/               # Business logic and use cases
│
├── presentation/
│   ├── screens/              # Jetpack Compose screens
│   ├── viewmodel/            # ViewModels and state management
│   ├── intent/               # MVI user intents
│   └── state/                # UI state definitions
│
├── navigation/               # Navigation routes and NavManager
├── di/                       # Hilt dependency injection modules
├── ui/theme/                 # Material 3 theme, colors, typography
└── utils/                    # Shared utilities and resource wrappers
```

### Architectural Layers

**1. Presentation Layer**
- Built with Jetpack Compose for declarative UI development.
- ViewModels manage UI state using Kotlin StateFlow.
- MVI-style intents (`FeedIntent`) handle user interactions.
- Navigation Compose manages screen navigation and argument passing.
- Reactive UI updates based on loading, success, and error states.

**2. Domain Layer**
- Contains application business logic and use cases.
- Defines domain models and repository interfaces.
- Remains independent of Android frameworks and external data sources.

**3. Data Layer**
- Implements repository interfaces defined in the domain layer.
- Uses Retrofit for remote API communication.
- Handles DTOs, network responses, and data mapping.
- Provides data to the domain layer through repository implementations.

---

## 🛠️ Technology Stack

### Core & UI Development
- **Kotlin** – Primary programming language.
- **Jetpack Compose** – Modern declarative UI toolkit.
- **Material 3** – Modern Android UI components and theming.
- **Activity Compose** – Activity integration with Jetpack Compose.

### Architecture & State Management
- Clean Architecture
- MVVM / MVI
- ViewModel
- Kotlin Coroutines
- Flow, StateFlow, MutableStateFlow
- SavedStateHandle

### Dependency Injection
- Dagger Hilt
- KSP
- Hilt Navigation Compose

### Networking & Serialization
- Retrofit 3
- OkHttp 5
- OkHttp Logging Interceptor
- Gson
- Kotlinx Serialization

### Image Loading
- Coil 3
- Coil Compose
- Coil Network OkHttp

### Navigation
- Jetpack Navigation Compose
- Type-safe navigation arguments
- JSON serialization for navigation data

### Build & Configuration
- Gradle Version Catalog (`libs.versions.toml`)
- Android Gradle Plugin (AGP)
- Java 17 compatibility

---

## 📱 Key Features

### 1. Feed Module
- Fetches remote data through REST APIs.
- Implements reactive UI state management.
- Handles loading, success, and error scenarios.
- Uses `FeedHomeScreen` and `FeedWelcome` for feed presentation.
- Supports passing selected item details between screens through navigation arguments.

### 2. Registration Module
- Implements a multi-screen registration flow.
- Handles form inputs and validation.
- Uses Compose-based screens for a modern user experience.
- Supports navigation between registration screens.

### 3. Dependency Injection
- Modular Hilt configuration using `NetworkModule` and `AppModule`.
- Provides Retrofit and OkHttp instances.
- Manages repository bindings and dependency lifecycles.

### 4. Modern Android Development
- Declarative UI with Jetpack Compose.
- Reactive programming with Coroutines and Flow.
- Lifecycle-aware state management.
- Separation of concerns through Clean Architecture.
- Centralized dependency and build configuration.

---

## 🎯 Project Goals

This project serves as a practical demonstration of modern Android application development, focusing on:

- Building maintainable applications using Clean Architecture.
- Implementing MVVM and MVI-inspired presentation patterns.
- Managing asynchronous operations with Kotlin Coroutines and Flow.
- Developing reactive interfaces using Jetpack Compose.
- Integrating REST APIs using Retrofit and OkHttp.
- Managing dependencies with Hilt.
- Implementing scalable navigation and application structure.
