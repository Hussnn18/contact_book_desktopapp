# Contact Book Management System

A Java desktop application with a Swing GUI that demonstrates full CRUD operations for managing personal contacts, backed by a MySQL database. Built during a Java Summer Training Program (4th Semester).

## What It Does

- **Add** new contacts — name, phone, and email stored in MySQL
- **View** all contacts in a sortable table (sorted alphabetically by name)
- **Search** contacts by name or phone number using live keyword search
- **Delete** contacts by selecting a row and clicking Delete
- **Refresh** the contact list to sync latest data from the database
- Duplicate phone number detection with a user-friendly error dialog

## Tech Stack

| Component | Technology |
|-----------|-----------|
| Language | Java |
| GUI Framework | Java Swing |
| Database | MySQL |
| DB Driver | MySQL Connector/J (JDBC) |
| IDE | Eclipse |
| Architecture | 3-layer: Model · DAO · UI |

## Project Structure

```
contactbook/
└── src/
    ├── model/
    │   └── Contact.java        # Contact entity class (id, name, phone, email)
    ├── dao/
    │   └── ContactDAO.java     # Database operations (add, getAll, search, delete)
    ├── util/
    │   └── DBConnection.java   # MySQL JDBC connection utility
    └── ui/
        └── ContactBookUI.java  # Java Swing GUI — main application window
```

## Architecture

The project follows a clean 3-layer structure:

- **Model** (`Contact.java`) — plain Java class with getters representing a contact record
- **DAO** (`ContactDAO.java`) — all SQL logic using `PreparedStatement` for safe parameterized queries
- **UI** (`ContactBookUI.java`) — Swing window with `SwingWorker` for non-blocking database loads
- **Util** (`DBConnection.java`) — single-responsibility class for getting a MySQL connection via JDBC

## Database Setup

```sql
CREATE DATABASE contactbook;
USE contactbook;

CREATE TABLE contacts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(15) NOT NULL UNIQUE,
    email VARCHAR(100)
);
```

## How to Run

### Prerequisites
- Java JDK 8 or above
- MySQL Server running
- MySQL Connector/J JAR added to the project classpath

### Step 1 — Set up the database

Run the SQL above in MySQL Workbench or any SQL client.

### Step 2 — Update DB credentials

Open `src/util/DBConnection.java` and update:

```java
private static final String USER = "root";
private static final String PASS = "Husan1807";
```

### Step 3 — Add MySQL Connector JAR

- Download MySQL Connector/J from [mysql.com](https://dev.mysql.com/downloads/connector/j/)
- In Eclipse: Right-click project → **Build Path** → **Add External JARs** → select the `.jar` file

### Step 4 — Run the application

- Open `src/ui/ContactBookUI.java` in Eclipse
- Right-click → **Run As** → **Java Application**
- The Contact Book window will open

## Key Concepts Demonstrated

- **OOP Design** — encapsulation via private fields and getters in `Contact.java`
- **DAO Pattern** — database logic separated from UI completely
- **JDBC & PreparedStatement** — safe parameterized SQL queries, no SQL injection risk
- **Java Swing** — `JFrame`, `JTable`, `JTextField`, `DefaultTableModel`, `BorderLayout`, `GridLayout`
- **SwingWorker** — database loads run on a background thread, keeping the UI responsive
- **LIKE queries** — search works across both name and phone fields simultaneously
- **Exception handling** — duplicate phone numbers caught with `SQLIntegrityConstraintViolationException`

## Project Purpose

Developed as a capstone project during a Java Summer Training Program to demonstrate practical application of Java OOP, GUI development with Swing, and relational database integration using JDBC and MySQL.

---

*Developed by Husanpreet Singh,Harshdeep | B.Tech CSE, GNDEC
