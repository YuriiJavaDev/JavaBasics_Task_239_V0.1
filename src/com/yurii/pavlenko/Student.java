package com.yurii.pavlenko;

/**
 * Flexible Student model with 4-level constructor chaining.
 */
public class Student {
    public String studentName;
    public String studentGroup;
    public int studentScore;

    /**
     * PRIMARY Constructor: The final destination of the chain.
     */
    public Student(String name, String group, int score) {
        this.studentName = name;
        this.studentGroup = group;
        this.studentScore = score;
    }

    /**
     * SECONDARY Constructor: For name and group only.
     */
    public Student(String name, String group) {
        this(name, group, 0);
    }

    /**
     * TERTIARY Constructor: For name only.
     */
    public Student(String name) {
        this(name, "Unknown");
    }

    /**
     * QUATERNARY Constructor: For anonymous registration.
     */
    public Student() {
        this("Unknown");
    }
}