# 🩸 Blood Bank Management System (Android App)

## 📌 Overview
The **Blood Bank Management System** is a robust Android application designed to bridge the gap between blood donors and recipients. Originally built with Firebase, it has been migrated to a **local MySQL database** using JDBC for enhanced control over data and offline accessibility within local networks. 

The system streamlines blood donation tracking, request management, and real-time inventory monitoring to save lives during medical emergencies.

---

<p align="center">
  <img src="UI-preview\Blood_Bank_UI_Showcase.png" alt="UI" width="" />
</p>


## 🚀 Key Features

- 🔐 **Authentication:** Secure user registration and login using JDBC-based credentials and `SharedPreferences` session management.
- 👤 **Profile Management:** Users can update their personal details, blood group, and contact information.
- 🩸 **Donor Discovery:** Search for available blood donors by city and blood group.
- 📢 **Blood Requests:** Raise emergency blood requests with real-time status tracking (Pending, Approved, Rejected, Completed).
- 📦 **Inventory Management:** Tracks blood stock across different groups (A+, O-, etc.) and manages expiry dates.
- 🛠️ **Admin Dashboard:** Centralized control for managing users, approving requests, and monitoring the blood supply chain.

---

## 🏗️ System Architecture

- **Frontend:** Native Android (Java + XML) using Material Design components.
- **Backend Logic:** Asynchronous database operations using `ExecutorService` and `Handler` to ensure a smooth UI experience.
- **Data Layer:** Local MySQL Database accessed via JDBC.
- **Session Persistence:** `SharedPreferences` for maintaining login states without relying on external cloud providers.

---

## 🛠️ Tech Stack & Dependencies

- **Language:** Java
- **UI Framework:** XML (Android Layouts)
- **Database:** MySQL 5.1.x
- **Connector:** `mysql:mysql-connector-java:5.1.49` (Android-compatible version)
- **Network:** `usesCleartextTraffic="true"` for local DB connections.
- **Build System:** Gradle (Kotlin DSL)

---

## ⚙️ Installation & Setup

### 1. Database Configuration
1. Install **MySQL Server** on your host machine.
2. The schema is automatically managed by the `DatabaseHelper.java` class upon first connection, but you can manually use `schema.sql` if provided.
3. Ensure your MySQL user has sufficient permissions to `CREATE` and `INSERT`.

### 2. Configure Local Environment
Create or edit `local.properties` in the project root and add your database credentials:
```properties
db.url=jdbc:mysql://YOUR_COMPUTER_IP:3306/blood_bank?useSSL=false
db.user=your_username
db.pass=your_password
```
*Note: Use your local IPv4 address (e.g., `192.168.1.5`) instead of `localhost` so the Android device can reach the server.*

### 3. Build & Run
1. Open the project in **Android Studio**.
2. Sync Gradle to download the `mysql-connector-java:5.1.49`.
3. Connect an Android device (connected to the same Wi-Fi as the DB server).
4. Click **Run ▶️**.

---

## 🛠️ Migration Details (Firebase to MySQL)

This project underwent a significant refactor to replace Firebase dependencies:
- **Auth:** Migrated from `FirebaseAuth` to custom SQL queries.
- **Database:** Replaced `FirebaseDatabase` (NoSQL) with `JDBC` (SQL).
- **Driver Compatibility:** Specific use of MySQL Connector `5.1.49` to avoid `NoClassDefFoundError` related to `java.sql.SQLType` in modern JDBC 8.x drivers on Android.
- **Dynamic Schema:** The `DatabaseHelper` class ensures tables like `users`, `donors`, `blood_requests`, and `blood_inventory` exist on startup.

---

## 🤝 Contribution
Contributions are welcome! If you find bugs or want to suggest features, please open an issue or submit a pull request.

---

## 👨‍💻 Developer
**Amrut More**  
*Refactored and Migrated to MySQL for Local Network Resilience.*
