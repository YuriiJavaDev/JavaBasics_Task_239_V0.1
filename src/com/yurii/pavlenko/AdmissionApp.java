package com.yurii.pavlenko;

/**
 * Main application orchestrating the student admission process.
 */
public class AdmissionApp {

    public static void main(String[] args) {
        AdmissionService service = new AdmissionService();
        StudentReporter reporter = new StudentReporter();

        // Registering four students using different scenarios
        Student full = service.enrollFull("Alice", "Physics", 95);
        Student noScore = service.enrollPartial("Boris", "Mathematics");
        Student nameOnly = service.enrollNameOnly("Svetlana");
        Student empty = service.enrollAnonymous();

        System.out.println("[SYSTEM]: Admission complete. Student profiles:");

        // Displaying results
        reporter.printStudentInfo(full);
        reporter.printStudentInfo(noScore);
        reporter.printStudentInfo(nameOnly);
        reporter.printStudentInfo(empty);
    }
}