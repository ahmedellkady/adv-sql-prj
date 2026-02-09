# 📘 Examination System (Advanced SQL Project)

A desktop-based **Examination System** built using **JavaFX**, **JDBC**, and **Microsoft SQL Server**.  
The project demonstrates advanced SQL concepts such as **stored procedures**, **exam generation**, **student answers tracking**, and **automatic exam correction**.

This project is developed as part of an **Advanced SQL** academic assignment.

---

## ✨ Features

- 🔐 Student login using email & password
- 📚 Display enrolled courses for the logged-in student
- 📝 Generate exams dynamically per course
- ❓ Load questions and choices from the database
- ⚠️ Validate unanswered questions before exam submission
- 🤖 Automatic exam correction using SQL stored procedures
- 📊 Display final score after correction
- 🧠 Session-based exam state management

---

## 🏗️ Project Structure

```

└── examination-system/
    ├── pom.xml
    └── src/
        ├── main/
            ├── java/
            │   └── com/
            │       └── example/
            │           ├── App.java
            │           ├── controller/
            │           │   ├── CoursesController.java
            │           │   ├── ExamController.java
            │           │   └── LoginController.java
            │           ├── dao/
            │           │   ├── CoursesDao.java
            │           │   ├── Db.java
            │           │   ├── ExamDao.java
            │           │   ├── StudentAnswerDao.java
            │           │   └── StudentDao.java
            │           ├── model/
            │           │   ├── Choice.java
            │           │   ├── Course.java
            │           │   ├── Exam.java
            │           │   ├── Question.java
            │           │   ├── Student.java
            │           │   ├── StudentAnswer.java
            │           │   └── StudentExam.java
            │           ├── service/
            │           │   ├── AuthService.java
            │           │   ├── CoursesService.java
            │           │   └── ExamService.java
            │           ├── ui/
            │           │   ├── SceneNavigator.java
            │           │   └── Session.java
            │           └── util/
            │               └── Validation.java
            └── resources/
                ├── application.properties
                └── fxml/
                    ├── courses.fxml
                    ├── exam.fxml
                    └── login.fxml
```
---

## 🛠️ Tech Stack

- Java 17
- JavaFX
- Maven
- Microsoft SQL Server
- JDBC (Callable Statements)
- FXML

---

## 🗄️ Database Backup (Included)

This repository contains a SQL Server database backup file:

```database/ExaminationSystem.bak```

## 🧩 Required Stored Procedures

- sp_student_get_by_email_and_pass2
- sp_student_courses_get_all
- sp_generate_exam_for_student
- sp_questions_by_exam_id
- sp_choices_by_question_id
- sp_student_answer_create
- sp_correct_exam

## ▶️ How to Run

### ✅ Prerequisites
- **Java 17** installed
- **Maven** installed (or use your IDE’s Maven)
- **Microsoft SQL Server** running
- Database: **ExaminationSystem**
- All required **stored procedures** created in SQL Server

### 1) Configure Database Connection
```src/main/resources/application.properties```

```properties
db.url=jdbc:sqlserver://localhost:1433;databaseName=ExaminationSystem;encrypt=false
db.user=examination_system
db.password=examination_system
```

### 2) Run the Application

```From the project directory, run the following command:```

```bash
mvn clean javafx:run
```

## ⚠️ Validation & Error Handling

- Empty input validation (email/password)

- Invalid credentials handling

- Warning when there are unanswered questions before submitting

- Database connection error handling

- Session-based exam answer tracking

## 📌 Notes

- The business logic is database-driven

- Exam correction is performed fully in SQL via stored procedures

- No ORM is used (pure JDBC) to keep the focus on SQL and stored procedures

- This project is designed for academic / educational use