package com.example.interview_preparation;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.*;
import java.util.stream.Collectors;

public class StudentGroupingExample {

    public static void main(String[] args) {

        List<Student> students = Arrays.asList(
                new Student("Anuj", 80, "IT"),
                new Student("Rahul", 70, "IT"),
                new Student("Amit", 40, "HR"),
                new Student("Vikas", 30, "HR"),
                new Student("Mohit", 90, "Finance")
        );

        Map<String, List<Student>> result =
                students.stream()
                        .filter(student -> student.getMarks() > 35)
                        .collect(Collectors.groupingBy(
                                Student::getDepartment
                        ));

        result.forEach((department, studentList) -> {
            System.out.println(department + " -> " + studentList);
        });
    }
}

class Student {

    private String name;
    private int marks;
    private String department;

    public Student(String name, int marks, String department) {
        this.name = name;
        this.marks = marks;
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return name + "(" + marks + ")";
    }
}