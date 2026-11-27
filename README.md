# TP 4 – From Class Diagrams to Java

University of Bordj Bou Arreridj
Faculty of Mathematics and Informatics
Computer Science Department

Software Engineering – 3rd Year ISIL / ING
Academic Year 2026–2027

## 1. Project Description

This project implements the library domain model using Java.

The objective is to translate UML class diagrams into Java classes,
implement relationships between objects, and verify the implementation
using JUnit 5 unit tests.

## 2. Technologies

- Java 17
- Maven
- JUnit 5
- PlantUML
- IntelliJ IDEA / Eclipse / VS Code

## 3. Project Structure

```text
tp2-lib/

│
├── pom.xml
├── README.md
│
└──UML TP4
│    ├── library-model.puml
│   ├── library-model.png
│    │
│    ├── library-design.puml
│    ├── library-design.png
│    │
│    ├── object-diagram.puml
│    ├   ── object-diagram.png
│    │
│    ├── NAVIGABILITY.md
│    └── ANSWERS.md
│
└── src/
    ├── main/
    │   └── java/
    │       └── library/
    │           └── model/
    │               ├── Author.java
    │               ├── Book.java
    │               ├── Copy.java
    │               ├── CopyStatus.java
    │               ├── Loan.java
    │               ├── Member.java
    │               ├── Reservation.java
    │               ├── StudentMember.java
    │               └── TeacherMember.java
    │
    └── test/
        └── java/
            └── library/
                └── model/
                    └── ModelTest.java