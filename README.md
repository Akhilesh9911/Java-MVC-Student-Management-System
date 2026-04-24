# 📘 Java MVC Student Management System

## 📌 Project Overview

A console-based Student Management System built using Java that follows the **MVC (Model–View–Controller)** architecture along with a layered design approach.
The project demonstrates how to organize code into separate components for better maintainability, scalability, and clarity.

---

## 🧱 Architecture

```
Model        → Student (data representation)
Repository   → StudentRepository (data handling)
Service      → StudentService (business logic)
View         → StudentView (user interaction)
Controller   → StudentController (application flow)
Main         → App (entry point)
```

---

## ⚙️ Features

* Add new student
* View student by ID
* View all students
* Delete student
* Menu-driven console interaction
* Basic input validation

---

## 📂 Project Structure

```
src/
 └── com.yourname.studentapp/
      ├── model/
      │     └── Student.java
      ├── repository/
      │     └── StudentRepository.java
      ├── service/
      │     └── StudentService.java
      ├── view/
      │     └── StudentView.java
      ├── controller/
      │     └── StudentController.java
      └── App.java
```

---

## 🧠 Key Concepts Used

* MVC architecture
* Separation of concerns
* Encapsulation (getters/setters)
* Layered design (Controller–Service–Repository)
* Collection framework (HashMap for storage)

---

## ⚠️ Current Scope

* In-memory data storage (no database)
* Console-based interface
* Supports basic CRUD operations
