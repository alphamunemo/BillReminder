# BillReminder 📱

BillReminder is an Android application that helps users manage recurring bills, track payment status, and receive timely reminders before due dates. The app is designed with a clean UI, offline-first persistence, and a predictable unidirectional data flow to ensure reliability and maintainability.

---

## 🚀 Features

### Bill Management
- Add, edit, and delete bills
- Store bill name, amount, due date, description, payment status, and auto-pay flag
- View detailed bill information on a dedicated screen

### Search & Filtering
- Search bills by name using a Jetpack Compose search bar
- Real-time filtering as the user types

### Transaction History
- Track bill payment history
- Supports both **manual** and **auto-pay** transactions
- View a chronological transaction history screen

### Reminders & Notifications
- Automatic reminders scheduled using WorkManager
- Notifications:
  - 1 day before bill due date
  - 5 days before auto-pay deduction (if enabled)
- Notification channels handled for Android 8+

### Offline-First with Remote Sync
- Local persistence using Room database
- Remote bill data fetched via Retrofit (JSON API)
- Falls back to local data if network fails

---

## 🧱 Architecture

The app follows a **unidirectional data flow** using a reducer-based **MVL (Model-View-Logic)** approach:


### Key Architectural Components
- **State Management:** `StateFlow`
- **Reducer:** Pure function that transforms state based on actions
- **ViewModel:** Orchestrates data flow and side effects
- **Repository:** Single source of truth (Room + Retrofit)
- **Room Database:** Local persistence
- **WorkManager:** Background reminders and notifications

This architecture ensures:
- Predictable state updates
- Easier testing and debugging
- Clear separation of concerns

---

## 🛠 Tech Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose (Material 3)
- **Architecture:** MVL (Reducer-based) + ViewModel
- **State Management:** StateFlow
- **Database:** Room
- **Networking:** Retrofit + Gson
- **Background Tasks:** WorkManager
- **Notifications:** Notification Channels
- **Navigation:** Navigation Compose

---

## 📱 Screens

- Home Screen (Bill list + search + pull-to-refresh)
- Bill Details Screen
- Add / Edit Bill Screen
- Transaction History Screen

---

## ▶️ How to Run the Project

1. Clone the repository:
   ```bash
   git clone https://github.com/alphamunemo/BillReminder.git









