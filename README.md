# TernakKU - Mobile Application Development (PAM) UCP 2

TernakKU is an Android application built with Kotlin and Jetpack Compose for managing livestock data. It is the final submission for the Mobile Application Development (PAM) UCP 2 assignment.

## Features
* **Authentication:** Secure JWT-based User Registration and Login.
* **Livestock Management (CRUDS):**
  * **Create:** Add new livestock entries.
  * **Read:** View a list of all available livestock.
  * **Update:** Edit existing livestock details.
  * **Delete:** Remove livestock records.
  * **Show:** View detailed information about specific livestock.
* **Localization:** Dynamic switching between Indonesian (ID) and English (EN) without requiring app restarts.
* **Modern UI:** Built entirely with declarative Jetpack Compose and Material Design 3.

## Architecture & Technologies
This project adheres to modern Android development practices, specifically utilizing the **MVVM (Model-View-ViewModel)** architecture pattern to ensure a clean separation of concerns.

* **Language:** Kotlin
* **UI Toolkit:** Jetpack Compose (Material 3)
* **Architecture:** MVVM (Model - View - ViewModel)
* **Navigation:** Jetpack Navigation Compose
* **Network Integration:** Retrofit2 & OkHttp3 (with Interceptors for JWT Injection)
* **Local Storage:** Androidx DataStore (Preferences) for Session Management (Auth Token & Language state)
* **Concurrency:** Kotlin Coroutines & StateFlow for reactive UI updates

## Project Structure
```text
com.ilyas.ternakku
├── data
│   ├── local       # SessionManager (DataStore)
│   ├── model       # Data Classes for Requests/Responses
│   └── network     # ApiClient and Retrofit ApiService
├── repository      # Data handling and API calls (AuthRepository, HewanRepository)
├── ui
│   ├── navigation  # NavGraph and Screen definitions
│   ├── screen      # Compose UI Screens (Auth, Hewan)
│   ├── theme       # Compose Material 3 Theme setup
│   └── viewmodel   # ViewModels handling business logic and StateFlows
└── utils           # Utilities (AppStrings for localization, UIState, ViewModelFactory)
```

## Setup & Installation

### Prerequisites
1. **Android Studio:** Jellyfish | 2023.3.1 or newer is recommended.
2. **Backend Server:** Ensure the Express.js backend server is running locally on port `3000`.

### Running the App
1. Clone this repository:
   ```bash
   git clone https://github.com/ilyaspasha1/UCP2PAM_0147.git
   ```
2. Open the cloned `UCP2PAM_0147` repository folder directly in Android Studio.
3. Sync the project with Gradle files.
4. By default, the app is configured to connect to the backend via the Android Emulator local loopback address (`http://10.0.2.2:3000/`). 
   * *Note: If you are running the app on a physical Android device, you must update the `BASE_URL` in `ApiClient.kt` to match your computer's local network IP address (e.g., `http://192.168.x.x:3000/`).*
5. Build and run the app on an emulator or a physical device.

## Screenshots

| Login | Livestock List | Livestock Details | Add Livestock |
| :---: | :---: | :---: | :---: |
| <img src="screenshots/login.png" width="220"/> | <img src="screenshots/livestock_list.png" width="220"/> | <img src="screenshots/livestock_detail.png" width="220"/> | <img src="screenshots/form_hewan.png" width="220"/> |

## Author
* **Name:** Muhammad Ilyas
* **NIM:** *(Insert your NIM here)*
* **Class:** D
