# Assignment 1: Object-Oriented Student Management System

## A. Project Overview
This project implements a Student Management System in Java using core Object-Oriented Programming principles. The goal of the program is to manage student academic records, track earned credits and GPAs, and organize students into courses.

The project integrates fundamental Java concepts-including primitive data types, conditional statements, loops, and arrays of objects-with OOP design patterns such as encapsulation, data hiding via private fields, controlled state modification through getters/setters, and class composition.



## B. Class Descriptions

### 1. Student Class
Represents an individual student and encapsulates their personal and academic information.
* Private Fields: name (`String`), id (`int`), major (`String`), gpa (`double`), credits (`int`).
* Constructor: Student(String name, int id, String major) initializes student details and sets default values gpa = 0.0 and credits = 0.
* Key Methods:
  * Getters and setters for all private fields.
  * addCredits(int c) — increases the student’s total earned credits.
  * updateGPA(double newGPA) — updates the student’s current GPA.
  * isHonors() — returns true if gpa >= 3.5, otherwise false.
  * toString() — returns a formatted summary of the student’s attributes.

### 2. Course Class
Represents an academic course and demonstrates composition by maintaining an internal array of Student objects (`Student[] students`).
* Private Fields: courseName (`String`), instructor (`String`), students (`Student[]`).
* Constructor: Course(String courseName, String instructor, int size) initializes course metadata and allocates the students array of the specified capacity.
* Key Methods:
  * addStudent(Student s, int index) — inserts a Student object at the given index.
  * courseAverageGPA() — iterates over enrolled students and computes the mean GPA.
  * highestCreditStudent() — finds and returns the Student object with the highest number of earned credits.
  * toString() — returns a summary of the course, instructor, and enrolled students.

### 3. Main Driver Class
Instantiates sample Student objects, updates their credits and GPAs, enrolls them in a Course, and executes static array-processing utilities (`getTopStudent`, countHonors, and `totalCredits`).



## C. Instructions to Compile and Run

1. Open a terminal and navigate to the src/ directory:
   ```bash
   cd src
2. Compile all Java source files:
   ```bash
   javac *.java
3. Run the main driver program:
   ```bash
   java Main

## D. Screenshots
### Program Console Output:
![Program Console Output:](docs/screenshots/output.png)

## E. Reflection
Through this assignment, I practiced designing a multi-class Java application and applying encapsulation to protect object state using private modifiers and public methods. Working with arrays of objects and implementing composition between Course and Student helped clarify how objects interact and pass references in memory.
The main technical challenge was handling null references when iterating over arrays of objects which initially caused a NullPointerException. Adding explicit null checks resolved the issue and demonstrated why defensive programming and encapsulation make code safer, easier to debug, and simpler to maintain. 