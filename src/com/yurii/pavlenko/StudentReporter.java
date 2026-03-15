package com.yurii.pavlenko;

/**
 * Service responsible for displaying student profiles.
 */
public class StudentReporter {
    public void printStudentInfo(Student s) {
        System.out.println("Name: " + s.studentName + ", Group: " + s.studentGroup + ", Score: " + s.studentScore);
    }
}