
<h1 align="center">🛤️ Journeo</h1>
<p align="center"><i>A Railway Reservation & Ticketing System (Java CLI — Phase 1)</i></p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-1.8-blue"/>
  <img src="https://img.shields.io/badge/Gradle-Build-orange"/>
  <img src="https://img.shields.io/badge/License-MIT-green"/>
  <img src="https://img.shields.io/badge/Status-Phase%201%20Complete-brightgreen"/>
</p>

---

[//]: # (## 🎥 Demo)

[//]: # ()
[//]: # (Here’s a quick look at the CLI in action:)

[//]: # ()
[//]: # (![CLI Demo]&#40;assets/demo.gif&#41;)

[//]: # ()
[//]: # (---)

## 📑 Table of Contents

* [About](#-about-journeo)
* [Features](#-features)
* [Upcoming Features](#-upcoming-features)
* [Tech Stack](#-tech-stack)
* [Core Concepts Used](#-core-concepts-used)
* [Project Structure](#-project-structure)
* [How to Run](#-how-to-run)
* [Screenshots](#-screenshots)
* [Development Roadmap](#-development-roadmap)
* [License](#-license)
* [Contact](#-contact)

---

## 🌟 About Journeo

Journeo is a **Java-based Command Line Interface (CLI) application** that manages **railway reservation and ticket booking**.

This is **Phase 1 (CLI + JSON storage)**.
Future phases will expand to:

* SQL database integration
* Spring Boot REST API
* Microservices deployment
* GUI/Web version

---

## 📌 Features

* 🎫 Book & cancel tickets
* 🔍 Search trains by source/destination
* 👤 User authentication with password hashing (BCrypt)
* 📦 Data persistence with JSON storage
* 🖥️ Menu-driven CLI

### ✨ Highlights

* Secure login system with **hashed passwords (BCrypt)**
* **JSON-based persistence** without needing SQL
* Intuitive CLI with modular architecture

---

## 🚀 Upcoming Features

* [ ] MySQL/PostgreSQL integration
* [ ] Spring Boot REST API
* [ ] Microservices architecture
* [ ] Multithreading for concurrent bookings
* [ ] GUI version (JavaFX/Web UI)

---

## 🛠️ Tech Stack

| Layer      | Technology                             |
| ---------- | -------------------------------------- |
| Language   | Java 1.8 (Amazon Corretto recommended) |
| Build Tool | Gradle                                 |
| Storage    | JSON (Jackson ObjectMapper)            |
| Security   | BCrypt Password Hashing                |
| Future     | Spring Boot, SQL, Microservices        |

---

## 🧩 Core Concepts Used

* Object-Oriented Programming (OOP)
* File Handling & JSON Storage
* Exception Handling
* Java Collections Framework
* Modular Code Design (services, entities, utils)

---

## 📂 Project Structure

```
app/
├── data/                        # JSON data storage
├── railway/reservation/         # Main package
│   ├── App.java                  # Entry point
│   ├── entities/                 # POJO classes (Train, User, Booking)
│   ├── services/                 # Business logic classes
│   ├── util/                     # Utilities (PasswordUtils, FileUtils)
└── build.gradle                  # Gradle build configuration
```

---

## 💻 How to Run

1️⃣ **Clone the repository**

[//]: # (```bash)

[//]: # (#git clone https://github.com/khushi-s/railway-reservation-system.git)

[//]: # (#cd railway-reservation-system)

[//]: # (```)

2️⃣ **Open in IntelliJ IDEA / VS Code**

* Set **Project SDK** to Java 1.8
* Language level: 8 (Lambdas, Type Annotations)

3️⃣ **Run with Gradle**

```bash
.\gradlew run --console=plain
```

---

[//]: # (## 📷 Screenshots)

[//]: # ()
[//]: # (> *&#40;CLI screenshots or GIFs can be added here later&#41;*)

[//]: # ()
[//]: # (---)

## 📅 Development Roadmap

* [x] JSON storage & CLI menu
* [ ] MySQL integration
* [ ] Spring Boot API
* [ ] Microservices architecture
* [ ] Multithreading
* [ ] GUI version

---

## 📜 License

This project is licensed under the **MIT License**.

---
## 📬 Contact

<p align="center">
  <a href="mailto:janvi.raj2026@gmail.com">
    <img src="https://img.shields.io/badge/Email-D14836?style=for-the-badge&logo=gmail&logoColor=white"/>
  </a>
  <a href="https://www.linkedin.com/in/janvi-raj-276513316">
    <img src="https://img.shields.io/badge/LinkedIn-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white"/>
  </a>
  <a href="https://github.com/Janvi-Raj11">
    <img src="https://img.shields.io/badge/GitHub-100000?style=for-the-badge&logo=github&logoColor=white"/>
  </a>
</p>
