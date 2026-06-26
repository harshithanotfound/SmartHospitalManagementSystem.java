# 🏥 Smart Hospital Management System

A Java-based Smart Hospital Management System designed to simplify hospital operations using modern Java programming concepts. This project demonstrates Object-Oriented Programming, Multithreading, Collections Framework, Java I/O, Generics, Lambda Expressions, and Exception Handling in a real-world healthcare management scenario.

---

# 📌 Project Overview

The system provides an intelligent approach to hospital management by automating patient registration, doctor scheduling, emergency patient prioritization, medicine inventory management, report generation, notifications, and data backup.

Unlike a traditional CRUD application, this project integrates multiple advanced Java concepts into a single modular application.

---

# 🎯 Objectives

- Manage patient records efficiently
- Schedule doctor appointments
- Prioritize emergency patients automatically
- Maintain medicine inventory
- Generate hospital reports
- Perform background tasks using multithreading
- Demonstrate modern Java programming practices

---

# ✨ Features

## 1. Patient Registration
- Register new patients
- Validate patient details
- Store patient information

## 2. Doctor Management
- Add doctors
- Maintain doctor specialization
- Schedule appointments

## 3. Emergency Queue
- Priority-based emergency patient handling
- Highest priority patients treated first
- Uses PriorityQueue

## 4. Medicine Inventory
- Add medicines
- Update stock
- Automatic low-stock detection

## 5. Report Generation
- Generate hospital reports
- Save reports as text files
- Display patient statistics

## 6. Notifications
- Notify important hospital events
- Appointment notifications
- Emergency alerts

## 7. Backup System
- Automatically create patient backup files

---

# 🧠 Java Concepts Used

## Collections Framework

- ArrayList
- HashMap
- TreeMap
- LinkedList
- PriorityQueue
- Deque

---

## Multithreading

Five background threads are implemented:

- Patient Queue Thread
- Emergency Processing Thread
- Medicine Restock Thread
- Backup Thread
- Notification Thread

---

## Java I/O

- FileWriter
- FileReader
- BufferedWriter
- Report Generation
- Patient Backup

---

## Generics

Generic Repository Class

```java
Repository<T>
```

---

## Lambda Expressions

Examples include:

- Sorting patients
- Filtering medicines
- Stream API
- forEach()

---

## Exception Handling

- try-catch
- IllegalArgumentException
- Input validation

---

# 🏗 Project Structure

```
SmartHospitalManagement/

│
├── SmartHospitalManagementSystem.java
├── reports/
│     hospital_report.txt
├── backup/
│     patient_backup.txt
└── README.md
```

---

# ⚙ Technologies Used

- Java 17/21
- Collections Framework
- Java Threads
- Java I/O
- Java Streams
- Generics
- Lambda Expressions

---

# ▶ How to Run

## Compile

```bash
javac SmartHospitalManagementSystem.java
```

## Run

```bash
java SmartHospitalManagementSystem
```

---

# 📋 Menu

```
1. Register Patient
2. Add Doctor
3. Schedule Appointment
4. Add Emergency Patient
5. Medicine Inventory
6. Generate Report
7. Show Patients
8. Run Background Threads
9. Exit
```

---

# 📂 Generated Files

```
reports/
    hospital_report.txt

backup/
    patient_backup.txt
```

---

# 💡 Future Enhancements

- MySQL Database Integration (JDBC)
- Servlet-Based Web Application
- Login Authentication
- Billing Module
- Patient History
- Email Notifications
- Dashboard Analytics
- Doctor Availability Calendar
- PDF Report Generation
- REST API Support

---

# 🎓 Learning Outcomes

This project demonstrates:

- Object-Oriented Programming
- Data Structures using Collections
- Concurrent Programming with Threads
- File Handling
- Generic Programming
- Functional Programming using Lambda
- Exception Handling
- Clean Code Practices

---

# 📸 Sample Output

```
===== SMART HOSPITAL MANAGEMENT SYSTEM =====

1. Register Patient
2. Add Doctor
3. Schedule Appointment
4. Add Emergency Patient
5. Medicine Inventory
6. Generate Report
7. Show Patients
8. Process Background Threads
9. Exit

Choose option:
```

---

# 👩‍💻 Author

**Harshitha A**

Java Developer | Machine Learning Enthusiast | Backend Developer

---

## ⭐ If you found this project useful, consider giving it a star.
