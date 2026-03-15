package com.yurii.pavlenko;

/**
 * Logic for processing different admission scenarios.
 */
public class AdmissionService {

    public Student enrollFull(String name, String group, int score) {
        return new Student(name, group, score);
    }

    public Student enrollPartial(String name, String group) {
        return new Student(name, group);
    }

    public Student enrollNameOnly(String name) {
        return new Student(name);
    }

    public Student enrollAnonymous() {
        return new Student();
    }
}