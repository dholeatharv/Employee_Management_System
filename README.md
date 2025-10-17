# 🧾 Employee Management System (EMS) – Spring Boot + JWT Security + PostgreSQL

## 🚀 Overview

The **Employee Management System (EMS)** is a full-stack backend application built with **Spring Boot**, **Spring Security (JWT)**, and **PostgreSQL**.  
It provides secure REST APIs to manage **employees** and **departments**, with role-based access control for Admin and User roles.

---

## 🛠️ Tech Stack

| Layer | Technology |
|--------|-------------|
| Backend Framework | Spring Boot (v3.5.6) |
| Security | Spring Security (JWT-based) |
| Database | PostgreSQL |
| ORM | Hibernate / Spring Data JPA |
| Build Tool | Maven |
| Language | Java 17+ |

---

## 🔒 Authentication & Authorization

The project uses **JWT (JSON Web Token)** for stateless authentication.

| Role | Permissions |
|------|--------------|
| `ADMIN` | Full access to employees and departments |
| `USER` | Read-only access to departments and limited access to employee data |

---

## 📁 Project Structure

