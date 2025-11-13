# Smart Campus Attendance System (Android App)

This repository contains the native Android application for the [Smart Campus Attendance System](https://github.com/poovithazhank2021-beep/smart-attendance-server). This app serves as the student-facing frontend, allowing students to securely mark their attendance from their personal devices.

This app is built in **Java** using **Android Studio** and connects to a live, deployed **Python/Django REST API** for all its data and logic.

---

## 🚀 Key Features

* **Secure Token Login:** The app uses a secure login screen that sends the user's credentials to the server and receives a `AuthToken` in return. This token is saved and used for all future API requests.
* **Active Class List:** After logging in, the app connects to the `/api/sessions/` endpoint to fetch and display a real-time list of all classes that are currently active.
* **Smart Attendance Marking:** When a student taps a class, the app sends a request to the `/api/mark/...` endpoint. The server (not the app) handles all the "smart logic" (IP-locking and Time-locking), and the app simply displays the "Success" or "Error" message it receives.
* **Attendance History:** A "View History" screen connects to the `/api/my-history/` endpoint to fetch and display a complete list of the student's past attendance, showing "Present" (in green) or "Absent" (in red) for each class.

---

## 🛠️ Technology Stack (Tech Stack)

* **Language:** Java
* **IDE:** Android Studio
* **Layouts:** XML
* **Networking:**
    * **Retrofit:** The most popular library for making type-safe network calls to the REST API.
    * **Gson:** Used to convert the server's JSON responses into Java objects (POJOs) for the app to use.
* **Backend:** This app is a client for a [Python/Django REST API backend](https://github.com/poovithazhank2021-beep/smart-attendance-server).