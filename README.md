# 🔐 Login & Sign-Up App (Android - Jetpack Compose)

A clean and modern **Login & Sign-Up Android application UI** built using **Jetpack Compose** in **Android Studio**.
This project focuses on designing responsive authentication screens with proper state handling, navigation, and reusable UI components.

> ⚠️ Note: This is a **frontend-only project**. No real authentication or backend integration is implemented.

---

## 📱 Features

### 🔑 Authentication Screens

* **Login Screen**

  * Email & Password input
  * Input validation (basic)
  * Password visibility toggle

* **Sign-Up Screen**

  * Name, Email, Password fields
  * Confirm password validation
  * User-friendly form layout

* **Navigation**

  * Smooth transition between Login and Sign-Up
  * Navigation using Jetpack Compose Navigation

---

### 🎨 UI/UX Highlights

* Fully built with **Jetpack Compose**
* Material Design 3 components
* Clean typography and spacing
* Responsive layouts for different screen sizes

---

## 🛠️ Tech Stack

* **Language:** Kotlin
* **UI Toolkit:** Jetpack Compose
* **IDE:** Android Studio

### Architecture (if applied)

* Single Activity Architecture
* MVVM *(optional — update if used)*

### State Management

* `remember`
* `mutableStateOf`
* State hoisting principles

### Navigation

* Jetpack Navigation Compose

---

## 📂 Project Structure

```id="p4k8zl"
com.example.authapp
│
├── Navigation/
│   └── NavGraph.kt
│
├── Screens/
│   ├── LoginScreen.kt
│   ├── SignupScreen.kt
│   └── WelcomeScreen.kt
│
├── Components/
│   ├── CustomTextField.kt
│   ├── PasswordField.kt
│   └── AuthButton.kt
│
├── UI/
│   └── Theme/
│
└── MainActivity.kt
```

---

## 🚀 Getting Started

### Prerequisites

* Android Studio (latest version recommended)
* Kotlin support enabled
* Android SDK configured

### Installation Steps

1. Clone the repository:

   ```bash
   git clone https://github.com/your-username/login-signup-compose.git
   ```

2. Open the project in Android Studio

3. Let Gradle sync complete

4. Run the app on:

   * Emulator OR
   * Physical Android device

---

## 🧠 Key Concepts Demonstrated

* **Composable functions**
* **State management in Compose**
* **Form handling & validation**
* **Reusable UI components**
* **Navigation between screens**
* **Separation of UI and logic**

---

## 🔍 Validation Logic (Example)

* Email format check
* Password length validation
* Confirm password match

You can expand this with:

* Regex validation
* Real-time error messages

---

## 🔧 Future Enhancements

* 🔗 Backend integration (Firebase Auth / REST API)
* 🔐 Secure authentication handling
* 💾 Remember Me functionality
* 🌙 Dark mode support
* 📲 Social login (Google, Facebook)

---

## ⚠️ Limitations

* No real authentication system
* No data persistence
* UI-only implementation

---

## 🤝 Contributing

Contributions are welcome!

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Submit a Pull Request

