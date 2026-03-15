# Student Admission: Ultimate Flexibility (JavaBasics_Task_239_V0.1)

## 📖 Description
An educational system must be resilient to incomplete data. This project implements a high-flexibility `Student` model using **4-level Constructor Chaining**. Whether a student provides full dossiers or just a name, the system uses the `this()` keyword to delegate initialization logic up the chain. This architectural pattern eliminates code duplication and ensures that default values ("Unknown", 0) are applied consistently across all entry points.

## 📋 Requirements Compliance
- **4-Level Chaining**: Linked four overloaded constructors into a single logical flow.
- **Default State Handling**: Standardized "Unknown" and 0 for missing student attributes.
- **State Integrity**: All initializations eventually pass through the primary 3-argument constructor.
- **Clean Architecture**: Separated the model from registration logic and reporting.
- **Naming Conventions**: Followed PascalCase for classes and camelCase for instance variables.

## 🚀 Architectural Stack
- Java 8+ (Advanced Constructor Chaining, 'this()' keyword)

## 🏗️ Implementation Details
The chain works like a waterfall:
1. `Student()` calls `Student(name)`.
2. `Student(name)` calls `Student(name, group)`.
3. `Student(name, group)` calls `Student(name, group, score)`.
4. `Student(name, group, score)` finally sets the fields.

## 📋 Expected result
```text
[SYSTEM]: Admission complete. Student profiles:
Name: Alice, Group: Physics, Score: 95
Name: Boris, Group: Mathematics, Score: 0
Name: Svetlana, Group: Unknown, Score: 0
Name: Unknown, Group: Unknown, Score: 0
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_239/
                ├── src/
                │   └── com/
                │       └── yurii/
                │           └── pavlenko/
                │               ├── Student.java
                │               ├── AdmissionService.java
                │               ├── StudentReporter.java
                │               └── AdmissionApp.java
                └── README.md

Code
```java
package com.yurii.pavlenko;

public class AdmissionApp {

    public static void main(String[] args) {
        AdmissionService service = new AdmissionService();
        StudentReporter reporter = new StudentReporter();

        Student full = service.enrollFull("Alice", "Physics", 95);
        Student noScore = service.enrollPartial("Boris", "Mathematics");
        Student nameOnly = service.enrollNameOnly("Svetlana");
        Student empty = service.enrollAnonymous();

        System.out.println("[SYSTEM]: Admission complete. Student profiles:");

        reporter.printStudentInfo(full);
        reporter.printStudentInfo(noScore);
        reporter.printStudentInfo(nameOnly);
        reporter.printStudentInfo(empty);
    }
}
```
```java
package com.yurii.pavlenko;

public class Student {
    public String studentName;
    public String studentGroup;
    public int studentScore;

    public Student(String name, String group, int score) {
        this.studentName = name;
        this.studentGroup = group;
        this.studentScore = score;
    }

    public Student(String name, String group) {
        this(name, group, 0);
    }

    public Student(String name) {
        this(name, "Unknown");
    }

    public Student() {
        this("Unknown");
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
