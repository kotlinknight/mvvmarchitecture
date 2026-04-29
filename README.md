
## 🚀 Project Overview
The app fetches data from the [Fake Store API](https://fakestoreapi.com/) to display a variety of products. It focuses on a robust architectural foundation, seamless navigation, and a vibrant, modern user interface.

## ✨ Key Features
- **Clean MVVM Architecture**: Strict separation of concerns between Data, Domain, and UI layers.
- **Reactive UI**: Built entirely with **Jetpack Compose** and **Material 3**, utilizing `StateFlow` to handle Loading, Success, and Error states.
- **Robust Networking**: Efficient JSON parsing using **Moshi (KSP)** with **Retrofit** and **OkHttp**.
- **Dependency Injection**: Fully decoupled components managed by **Hilt**.
- **Modern UI/UX**:
    - Full **Edge-to-Edge** display implementation.
    - Support for **Light, Dark, and Dynamic Color** modes.
    - Asynchronous image loading with **Coil**.
    - Custom **Adaptive App Icon**.
- **Navigation**: Seamless transitions between the Product Catalog and Product Details using **Compose Navigation**.

## 🛠️ Tech Stack & Libraries
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Design System**: Material 3
- **Architecture**: MVVM (Model-View-ViewModel)
- **Dependency Injection**: Hilt
- **Networking**: Retrofit, OkHttp, Moshi
- **Async Programming**: Coroutines & StateFlow
- **Image Loading**: Coil
- **JSON Parsing**: Moshi with KSP

## 🏗️ Architecture
The project follows the **MVVM (Model-View-ViewModel)** pattern to ensure the codebase is maintainable, testable, and scalable:

1.  **UI Layer (Compose)**: Observes the `StateFlow` from the ViewModel and renders the UI based on the current state.
2.  **ViewModel**: Manages UI state and handles communication between the UI and the Repository.
3.  **Repository Layer**: Acts as a single source of truth for data, coordinating between the network data source and the local cache (if applicable).
4.  **Data Source (Retrofit)**: Handles API requests to the Fake Store API.

## 🚀 Getting Started
1. **Clone the repository**:
   ```bash
   git clone https://github.com/kotlinknight/mvvmarchitecture.git
   ```
2. **Open the project** in Android Studio (Ladybug or newer).
3. **Build & Run**: Sync the project with Gradle files and run the `app` module on your device/emulator.

## 📄 License
```text
Copyright 2024 [Your Name]

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    [http://www.apache.org/licenses/LICENSE-2.0](http://www.apache.org/licenses/LICENSE-2.0)

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.
