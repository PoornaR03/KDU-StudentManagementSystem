# KDU Student Management System
## Kothalawala Defence University

A full-featured web-based Student Management System built with:
- **Backend:** Spring Boot 3.2
- **Frontend:** Thymeleaf + Bootstrap 5
- **Database:** PostgreSQL
- **Build Tool:** Maven
- **IDE:** IntelliJ IDEA Community Edition



## Features

| Feature | URL |
|---------|-----|
| Dashboard | http://localhost:8080 |
| List Students | http://localhost:8080/students |
| Add Student | http://localhost:8080/students/add |
| List Courses | http://localhost:8080/courses |
| Add Course | http://localhost:8080/courses/add |
| Audit Logs | http://localhost:8080/audit |

---

## How Features Work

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

