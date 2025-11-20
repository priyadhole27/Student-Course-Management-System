 Student Course Management System

A **console-based Java application** to manage student and course records, built using **JDBC** and **MySQL**. 
Designed with a clean, modular architecture following OOP principles and DAO pattern — perfect for learning backend development fundamentals.

---

## 🚀 Features

- ✅ Add new students and view all student records
- ✅ Add new courses and view all course records
- ✅ Connects to a MySQL database using JDBC
- ✅ Clean and simple menu-driven interface
- ✅ Organized code structure with POJO, DAO, and DB utility classes

---

## 🧰 Tech Stack

| Layer        | Technology        |
|--------------|-------------------|
| Language     | Java (Core, OOP)  |
| Database     | MySQL             |
| Connectivity | JDBC              |
| Tools        | VS Code / IntelliJ, Git, CMD/Terminal |

---

## ⚙️ Setup Instructions

### Prerequisites
- Java JDK 8 or higher
- MySQL Server 8.0+
- MySQL Workbench (recommended)

### Database Setup
1. **Create Database:**
   ```sql
   CREATE DATABASE student_course_db;
   USE student_course_db;
   ```

2. **Run Setup Script:**
   ```bash
   mysql -u root -p < database-setup.sql
   ```

### Configuration
1. **Set Database Password:**
   
   **Option A: Using Environment Variables (Recommended)**
   ```bash
   # Copy the example file
   cp env.example .env
   
   # Edit .env file and set your MySQL password
   DB_PASSWORD=your_actual_mysql_password
   ```
   
   **Option B: Direct Code Modification**
   - Modify `src/DBConnection.java` with your credentials (not recommended for shared repos)

### Run Application
```bash
# Compile
javac -cp "lib/mysql-connector-j-9.3.0.jar;src" src/*.java

# Run
java -cp "lib/mysql-connector-j-9.3.0.jar;src" Main
```

---