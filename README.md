# Student Registration System (Java Swing)

## Project overview
A desktop GUI application for registering and managing student details.

## Technology
- Java
- Java Swing (GUI)
- Object-Oriented Programming

## Features
- Register a student
- Validate required fields, email and 10-digit mobile number
- Prevent duplicate PRN numbers
- View registered students in a table
- Update and delete selected student records
- Clear the input form

## Requirements
- JDK 8 or later

## How to run (Windows)
1. Extract the ZIP file.
2. Open Command Prompt in the extracted project folder.
3. Compile:
   `javac -d out src/main/java/StudentRegistrationSystem.java`
4. Run:
   `java -cp out StudentRegistrationSystem`

## How to run (Ubuntu/Linux)
Open Terminal in the extracted project folder and run:
```bash
javac -d out src/main/java/StudentRegistrationSystem.java
java -cp out StudentRegistrationSystem
```

## Notes
- This version stores records in memory while the application is running.
- Records are cleared when the application is closed. Database/file storage is not included.
- Replace sample details with your own details if your college requires them.
