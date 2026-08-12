<div align="center">

# 👨‍💼 Employee Management System

### 🚀 A Java + JDBC + MySQL based Employee Management Application

Manage employee records with a simple, reliable and database-driven system.

<br>

![Java](https://img.shields.io/badge/Java-17%2B-orange?style=for-the-badge&logo=openjdk)
![JDBC](https://img.shields.io/badge/JDBC-Database%20Connectivity-blue?style=for-the-badge)
![MySQL](https://img.shields.io/badge/MySQL-Database-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Eclipse](https://img.shields.io/badge/Eclipse-IDE-2C2255?style=for-the-badge&logo=eclipseide)
![GitHub](https://img.shields.io/badge/GitHub-Repository-181717?style=for-the-badge&logo=github&logoColor=white)

</div>

---

## 🌟 Overview

**Employee Management System** is a Java-based application designed to
manage employee information using **JDBC and MySQL**.

The application provides complete **CRUD functionality**, allowing users
to add, view, search, update and delete employee records.

It demonstrates practical implementation of:

- ☕ Java
- 🔗 JDBC
- 🐬 MySQL
- 🧩 Object-Oriented Programming
- 🗄️ SQL
- 🔄 CRUD Operations
- 🔐 Prepared Statements
- 📦 DAO Architecture
- 🐙 Git & GitHub

---

## ✨ Key Features

<table>
<tr>

<td width="50%">

### 👤 Employee Management

- ➕ Add Employee
- 👥 View All Employees
- 🔍 Search Employee
- ✏️ Update Employee
- 🗑️ Delete Employee

</td>

<td width="50%">

### 🗄️ Database Features

- MySQL database integration
- JDBC connectivity
- PreparedStatement
- ResultSet
- Department information
- Persistent employee records

</td>

</tr>
</table>

---

## 🖥️ Project Preview

### 📊 Employee Management Dashboard

<p align="center">
  <img src="![Uploading Gemini_Generated_Image_x0pipgx0pipgx0pi.png…]()
" width="900">
</p>

> 📌 Replace this image with a screenshot of your actual application.

---

### 👥 Employee Records

<p align="center">
  <img src="screenshots/employees.png" width="900">
</p>

---

### ➕ Add Employee

<p align="center">
  <img src="screenshots/add-employee.png" width="900">
</p>

---

## 🏗️ Application Architecture

```text
                    👤 USER
                      │
                      ▼
             ┌─────────────────┐
             │   Main / UI     │
             └────────┬────────┘
                      │
                      ▼
             ┌─────────────────┐
             │  Employee DAO   │
             └────────┬────────┘
                      │
                      │ JDBC
                      ▼
             ┌─────────────────┐
             │   MySQL DB      │
             └────────┬────────┘
                      │
          ┌───────────┴───────────┐
          ▼                       ▼
     employees                departments
