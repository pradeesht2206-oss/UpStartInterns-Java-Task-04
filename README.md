
# UpStartInterns Java - Task 04
## Student Management System

### Project Description
A menu-driven Student Management System developed using Java.
It uses Object-Oriented Programming concepts to manage student
enrolment, grades, searching and reports.

### Features
- Enrol new students
- Update student marks
- Search students using ID
- Display all students
- Generate student reports
- Save and load student data using a text file
- Automatic data saving when exiting

### Class Hierarchy

Person.java
- Abstract base class
- Stores common student details such as ID, name and age.

Student.java
- Extends the Person class.
- Stores course and marks.
- Overrides displayDetails().

StudentManagement.java
- Manages student enrolment, grading, searching and reports.

FileHandler.java
- Reads student details from students.txt.
- Saves student details to students.txt.

Main.java
- Contains the main method.
- Provides the menu-driven interface.

### OOP Concepts Used
- Abstraction
- Inheritance
- Encapsulation
- Method Overriding

### Technologies Used
- Java
- ArrayList
- File Handling
- Object-Oriented Programming

### How to Run

1. Open the project folder in VS Code.
2. Open the terminal.
3. Compile the Java files:

   javac *.java

4. Run the application:

   java Main

### Data Storage
Student records are stored in students.txt.
The application automatically loads existing records
when it starts and saves records when it exits.

### Author
UpStartInterns Java Programming Intern
