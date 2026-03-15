# KDU Student Management System
## Kothalawala Defence University

A full-featured web-based Student Management System built with:
- **Backend:** Spring Boot 3.2
- **Frontend:** Thymeleaf + Bootstrap 5
- **Database:** PostgreSQL
- **Build Tool:** Maven
- **IDE:** IntelliJ IDEA Community Edition

---

## 📁 Project Structure

```
kdu-sms/
├── pom.xml
├── database-setup.sql
└── src/
    └── main/
        ├── java/com/kdu/sms/
        │   ├── SmsApplication.java          ← Main class
        │   ├── model/
        │   │   ├── Student.java
        │   │   ├── Course.java
        │   │   ├── CourseHistory.java
        │   │   └── AuditLog.java
        │   ├── repository/
        │   │   ├── StudentRepository.java
        │   │   ├── CourseRepository.java
        │   │   ├── CourseHistoryRepository.java
        │   │   └── AuditLogRepository.java
        │   ├── service/
        │   │   ├── StudentService.java
        │   │   └── CourseService.java
        │   ├── audit/
        │   │   └── AuditService.java
        │   └── controller/
        │       ├── HomeController.java
        │       ├── StudentController.java
        │       ├── CourseController.java
        │       └── AuditController.java
        └── resources/
            ├── application.properties
            └── templates/
                ├── fragments.html           ← Navbar + Sidebar
                ├── index.html               ← Dashboard
                ├── students/
                │   ├── list.html
                │   ├── form.html
                │   └── detail.html
                ├── courses/
                │   ├── list.html
                │   ├── form.html
                │   └── detail.html
                └── audit/
                    └── list.html
```

---

## 🚀 Step-by-Step Setup Guide

### STEP 1: Install Prerequisites

Make sure you have installed:
- ✅ **JDK 17** — https://adoptium.net
- ✅ **PostgreSQL 15+** — https://www.postgresql.org/download/
- ✅ **IntelliJ IDEA Community Edition** — https://www.jetbrains.com/idea/
- ✅ **Maven** — comes bundled with IntelliJ

---

### STEP 2: Set Up PostgreSQL Database

**Option A — Using pgAdmin (GUI):**
1. Open pgAdmin
2. Right-click "Databases" → Create → Database
3. Name it: `kdu_sms` → Save
4. Right-click `kdu_sms` → Query Tool
5. Open and run `database-setup.sql`

**Option B — Using Command Line:**
```bash
# Open terminal/command prompt
psql -U postgres

# Inside psql:
CREATE DATABASE kdu_sms;
\c kdu_sms
\i path/to/database-setup.sql
```

---

### STEP 3: Import Project into IntelliJ

1. Open IntelliJ IDEA
2. Click **File → Open**
3. Select the `kdu-sms` folder → OK
4. Wait for Maven to download dependencies (bottom status bar)
5. If prompted "Trust this project?" → Click **Trust Project**

---

### STEP 4: Configure Database Password

1. Open `src/main/resources/application.properties`
2. Change this line to your PostgreSQL password:
   ```properties
   spring.datasource.password=your_password_here
   ```
   Replace `your_password_here` with your actual postgres password.

---

### STEP 5: Run the Application

**In IntelliJ:**
1. Open `src/main/java/com/kdu/sms/SmsApplication.java`
2. Click the ▶ green play button next to `main()` method
3. OR right-click the file → Run 'SmsApplication'
4. Wait for: `Started SmsApplication in X seconds`

**Check the console for:**
```
Tomcat started on port(s): 8080
Started SmsApplication in 3.5 seconds
```

---

### STEP 6: Open the Application

Open your browser and go to:
```
http://localhost:8080
```

You should see the KDU SMS Dashboard! 🎉

---

## ✅ Features

| Feature | URL |
|---------|-----|
| Dashboard | http://localhost:8080 |
| List Students | http://localhost:8080/students |
| Add Student | http://localhost:8080/students/add |
| List Courses | http://localhost:8080/courses |
| Add Course | http://localhost:8080/courses/add |
| Audit Logs | http://localhost:8080/audit |

---

## 🔧 How Features Work

### Auto Student Number Generation
When you add a student, the system automatically generates a unique number:
- Format: `KDU-YYYY-XXXX`
- Example: `KDU-2024-0001`, `KDU-2024-0002`

### Course History
Every time a student's course changes, a history record is saved automatically.
View it on the Student Detail page.

### Audit Logging
Every Create/Update/Delete action is logged with:
- Entity type & ID
- Action performed
- Description
- Timestamp

---

## ❗ Common Issues & Fixes

**Error: "Connection refused" or "Could not connect to database"**
- Make sure PostgreSQL service is running
- Check your password in `application.properties`
- Make sure database `kdu_sms` exists

**Error: "Port 8080 already in use"**
- Add to `application.properties`: `server.port=9090`
- Then visit http://localhost:9090

**Lombok annotations not working (red underlines)**
- Go to: File → Settings → Plugins → search "Lombok" → Install
- Enable annotation processing: Settings → Build → Compiler → Annotation Processors → ✅ Enable

---

## 📞 Tech Stack Summary
- Spring Boot 3.2 + Spring Data JPA
- Thymeleaf templating engine
- PostgreSQL with Hibernate ORM
- Bootstrap 5 + Bootstrap Icons
- Maven build system
