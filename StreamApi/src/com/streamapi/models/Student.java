package com.streamapi.models;

import java.util.Arrays;

public class Student {
    public String name;
    public int[] marks; // 5 subjects

    public Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    public double percentage() {
        int total = Arrays.stream(marks).sum();
        return (total * 100.0) / (marks.length * 100);
    }
}
