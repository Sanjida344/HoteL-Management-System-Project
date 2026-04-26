# 🏨 Hotel Management System

> A Java Swing-based desktop application for automating hotel front-desk operations with dynamic invoicing and service tracking.

---

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#-features)
- [Project Structure](#-project-structure)
- [Requirements](#-requirements)
- [Installation](#-installation)
- [How to Run](#-how-to-run)
- [System Modules](#-system-modules)
- [Key Algorithms](#-key-algorithms)
- [Screenshots](#-screenshots)
- [Course Information](#-course-information)
- [License](#-license)

---

## 🎯 Overview

This project is a **desktop-based Hotel Management System** developed using **Java Swing** that automates hospitality operations. It provides a unified digital interface for guest registration, stay duration tracking, and miscellaneous service management with automated tax invoice generation.

**Key Achievements:**
- ✅ Secure administrative login system
- ✅ Dynamic reservation with date validation
- ✅ Unlimited service tracking
- ✅ 10% automated tax calculation
- ✅ Professional formatted invoice generation

---

## ✨ Features

| Feature | Description |
|---------|-------------|
| **Secure Login** | Administrative authentication (admin/1234) |
| **Guest Registration** | Check-in/check-out with date validation |
| **Service Tracking** | Add unlimited extra services dynamically |
| **Stay Calculation** | Automatic night calculation using java.time API |
| **Billing Engine** | Room total + services + 10% tax = Grand Total |
| **Invoice Generation** | Professional formatted final invoice |

---

## 📂 Project Structure

```
HotelManagementSystem/
├── src/
│   └── HotelManagementSystem.java    # Main application (270 lines)
├── README.md                          # This file
└── HotelManagementSystem_ProjectReport.docx  # Full project report
```

---

## 🔧 Requirements

- **Java Development Kit (JDK)** 8 or higher
- **IDE** (any of the following):
  - IntelliJ IDEA
  - NetBeans
  - Eclipse
  - VS Code with Java extensions
- **Hardware**: Standard PC with at least 4GB RAM

---

## 📥 Installation

1. **Clone/Download** the project folder
2. **Open** in your preferred Java IDE
3. **Set** the project SDK to JDK 8+
4. **Ready** to run!

---

## 🚀 How to Run

### Method 1: Command Line

```bash
# Navigate to src directory
cd HotelManagementSystem/src

# Compile the code
javac HotelManagementSystem.java

# Run the application
java HotelManagementSystem
```

### Method 2: IDE

1. Open `HotelManagementSystem.java` in your IDE
2. Right-click → Run
3. Application window will open

---

## 🖥️ System Modules

### 1. Login Module
- Secure entry point with username/password
- Default credentials: `admin` / `1234`
- Professional themed login panel

### 2. Dashboard
- Central navigation hub
- 4 main options: Reservation, Services, Billing, Logout
- Clean card-based navigation using CardLayout

### 3. Reservation Module
- Guest name and phone input
- Check-in/Check-out date selection
- Automatic night calculation using `ChronoUnit.DAYS.between()`

### 4. Service Module
- Add unlimited extra services
- Dynamic StringBuilder tracking
- Services: Dining, Spa, Laundry, etc.

### 5. Billing Engine
- Room Total: Nights × 2000 USD
- Service Total: Sum of all services
- Tax: 10% of (Room + Services)
- Grand Total: Room + Services + Tax

---

## 🔢 Key Algorithms

### Stay Duration Calculation
```java
totalNights = ChronoUnit.DAYS.between(
    LocalDate.parse(checkInField.getText()),
    LocalDate.parse(checkOutField.getText())
);
```

### Service Tracking (Unlimited)
```java
// StringBuilder dynamically appends services
serviceList.append(String.format(" - %-20s : %10.2f USD\n", sName, amt));
serviceTotal += amt;
```

### Billing Logic
```java
double roomTotal = totalNights * roomPrice;  // 2000 USD/night
double tax = (roomTotal + serviceTotal) * 0.10;
double grandTotal = roomTotal + serviceTotal + tax;
```

---

## 📸 Screenshots

The system features a **professional UI** with:

| Screen | Features |
|--------|----------|
| **Login Panel** | Administrative authentication, themed design |
| **Dashboard** | Navigation buttons, card layout navigation |
| **Reservation** | Guest info form, date pickers, demo fill button |
| **Service Entry** | Dynamic service tracking, unlimited additions |
| **Invoice** | Formatted tax invoice with all charges |

---

## 📚 Course Information

| Field | Details |
|-------|---------|
| **Course Title** | Object-Oriented Programming II Lab |
| **Course Code** | CSE 2110 |
| **Section** | 3D |
| **Student** | Sanjida Islam Trisha |
| **Student ID** | 11240321809 |
| **Institution** | Northern University of Business and Technology Khulna |
| **Supervisor** | Shovon Mandal [SM] |
| **Submission Date** | 26 February, 2026 |

---

## 📊 System Configuration

| Setting | Value |
|---------|-------|
| Room Rate | 2000 USD per night |
| Tax Rate | 10% |
| Default Login | admin / 1234 |
| Theme Colors | Professional blue & white |

---

## 🔮 Future Enhancements

- [ ] MySQL Database integration for permanent storage
- [ ] Web application version (MERN Stack)
- [ ] PDF invoice export functionality
- [ ] Multi-user support
- [ ] Payment processing integration

---

## 📄 License

This project was developed for **educational purposes** as part of the OOP II Lab course at Northern University of Business and Technology Khulna.

---

**Made with ☕ and Java Swing**
