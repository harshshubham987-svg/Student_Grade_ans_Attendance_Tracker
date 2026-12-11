# Student Grade & Attendance Tracker (Core Java)

A console-based Student Grade & Attendance Management system built using Core Java, Object-Oriented Programming (OOP), Java Collections (`ArrayList`, `HashMap`), Exception Handling, and File I/O persistence.

## Features
- **Add & Manage Student Records:** Store student ID, name, department, attendance percentage, and subject-wise marks.
- **Automated Grade & GPA Calculation:** Computes average percentage, letter grades (`O`, `A+`, `A`, `B`, `C`, `F`), and eligibility status (`>= 75%` attendance rule).
- **Search & Sorting:** Search students by ID/Name using `HashMap` lookups and rank top performers using `Comparator` / `Collections.sort`.
- **Exception Handling:** Custom exceptions (`InvalidMarksException`, `StudentNotFoundException`) and input validation.
- **CSV File Persistence:** Automatically exports and loads student records from `students_data.csv`.

## Project Structure
```text
StudentGradeTracker/
├── src/
│   ├── Student.java
│   ├── InvalidMarksException.java
│   ├── StudentNotFoundException.java
│   ├── StudentManager.java
│   └── Main.java
├── students_data.csv
└── README.md
```

## How to Compile & Run
```bash
cd StudentGradeTracker/src
javac *.java
java Main
```
