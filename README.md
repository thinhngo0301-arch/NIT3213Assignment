# 📱 NIT3213 Assignment – Android App

## Overview
This project is an Android application developed for the **NIT3213 Final Assignment**.  
It demonstrates:
- ✅ MVVM architecture with ViewModel + Repository
- ✅ Dependency Injection with **Hilt**
- ✅ API calls with **Retrofit + Moshi + OkHttp**
- ✅ Navigation with **Safe Args**
- ✅ RecyclerView for displaying API data
- ✅ Material Design 3 UI with ViewBinding

The app allows a student (campus **footscray**) to:
1. Log in with **First Name** + **Student ID**
2. Retrieve a `keypass` from the API
3. Use `keypass` to load a dashboard of entities
4. Tap an entity to view details

---

## Tech Stack
- **Kotlin**
- **Android Studio Koala+**
- **Min SDK 26 / Target SDK 34**
- **Hilt (Dagger)** for Dependency Injection
- **Retrofit + Moshi + OkHttp** for networking
- **Navigation Component** for screen navigation
- **RecyclerView** for lists

---

## Project Structure
```
app/
 └── java/com/example/NIT3213Assignment/
      ├── MyApplication.kt          # Hilt Application
      ├── home/common/UiState.kt
      ├── data/
      │   ├── model/             # Data models (AuthResponse, Entity, DashboardResponse)
      │   ├── network/            # ApiService + NetworkModule
      │   └── repo/              # DashboardRepository
      └── ui/
          ├── login/             # LoginFragment + LoginViewModel
          ├── dashboard/         # DashboardFragment + Adapter + ViewModel
          └── details/           # DetailsFragment
```

---

##  How to Build & Run

### Prerequisites
- Install **Android Studio (Koala or later)**
- JDK 17
- Android SDK 34 (or latest)

### Steps
1. Clone or download this project.
2. Open the project in **Android Studio**.
3. Allow Gradle to sync (internet required for dependencies).
4. Connect a physical device (Android 8.0+) or launch an emulator.
5. Click **Run ▶️** in Android Studio.

---

## Login Info
- **Campus:** Footscray (hard-coded)
- **Input required:**
    - First Name (e.g., *Steve*)
    - Student ID (numbers only, no “s”)

The app will call:
- `POST https://nit3213api.onrender.com/footscray/auth` → returns `keypass`
- `GET https://nit3213api.onrender.com/dashboard/{keypass}` → returns entity list

---

## Screens
- **Login Screen:** Enter First Name + Student ID
- **Dashboard Screen:** Shows list of entities in RecyclerView
- **Details Screen:** Displays details when item tapped

---

##  Notes
- `Entity.kt` must match the exact API JSON keys. Run the app once and check **Logcat** (`OkHttp` filter) to adjust fields.
- Built with **ViewBinding** enabled.
- Uses **Safe Args** for type-safe navigation.

---

