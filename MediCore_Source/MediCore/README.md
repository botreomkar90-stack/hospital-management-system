# 🏥 MediCore — Hospital Management System

A fully functional **Hospital Management System** built in **Java** using core OOP concepts, Collections Framework, and File I/O for data persistence.

---

## 📁 Project Structure

```
MediCore/
└── src/
    └── medicore/
        ├── Main.java                    ← Entry point
        ├── auth/
        │   ├── User.java                ← User model with roles
        │   └── AuthManager.java         ← Login & role-based access
        ├── models/
        │   ├── Patient.java
        │   ├── Doctor.java
        │   ├── Appointment.java
        │   ├── Ward.java
        │   ├── Medicine.java
        │   └── Bill.java
        └── managers/
            ├── FileManager.java         ← Data persistence (Serialization)
            ├── PatientManager.java
            ├── DoctorManager.java
            ├── AppointmentManager.java
            ├── WardManager.java
            ├── PharmacyManager.java
            └── BillingManager.java
```

---

## ✨ Features

| Module | Features |
|--------|----------|
| 👤 Patient | Register, View, Search, Update, Delete |
| 👨‍⚕️ Doctor | Add, View by department, Update, Remove, Manage slots |
| 📅 Appointments | Book, Cancel, Reschedule, Double-booking prevention |
| 🏨 Ward | Admit/Discharge patients, Track beds (General/ICU/Private) |
| 💊 Pharmacy | Inventory, Prescribe, Restock, Low-stock alerts |
| 🧾 Billing | Auto-generate bills, Payments, Export to text |
| 🔐 Auth | Admin / Doctor / Receptionist roles, Role-based access |

---

## 🚀 How to Run

### Prerequisites
- Java JDK 17 or higher
- VS Code with Extension Pack for Java (or any Java IDE)

### Compile & Run
```bash
# From the MediCore directory
javac -d out -sourcepath src $(find src -name "*.java")
java -cp out medicore.Main
```

### Default Login Credentials
| Role | Username | Password |
|------|----------|----------|
| Admin | `admin` | `admin123` |
| Doctor | `doctor1` | `doc123` |
| Receptionist | `receptionist` | `rec123` |

---

## 💾 Data Persistence
All data is saved automatically using Java Serialization in a `data/` folder created at runtime.

---

## 🛠️ Tech Stack
- **Language:** Java 17
- **Concepts:** OOP, Collections (HashMap, List), File I/O, Serialization, Enums
- **UI:** Console-based with formatted menus

---

## 👨‍💻 Author
**Omkar Botre** — BCS Graduate, Annasaheb Magar College, Pune
