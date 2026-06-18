package com.example.interview_preparation;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class EmployeeSecondHighestSalaryExample {

    private Long id;
    private String name;
    private Double salary;

    public EmployeeSecondHighestSalaryExample(
            Long id,
            String name,
            Double salary) {

        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Double getSalary() {
        return salary;
    }

    @Override
    public String toString() {

        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }

    public static void main(String[] args) {

        List<EmployeeSecondHighestSalaryExample> employees =
                Arrays.asList(

                        new EmployeeSecondHighestSalaryExample(
                                101L,
                                "Anuj",
                                50000.0),

                        new EmployeeSecondHighestSalaryExample(
                                102L,
                                "Rahul",
                                70000.0),

                        new EmployeeSecondHighestSalaryExample(
                                103L,
                                "Amit",
                                90000.0),

                        new EmployeeSecondHighestSalaryExample(
                                104L,
                                "Mohit",
                                60000.0)
                );

        EmployeeSecondHighestSalaryExample secondHighestEmployee =
                employees.stream()
                        .sorted(
                                Comparator.comparing(
                                                EmployeeSecondHighestSalaryExample::getSalary)
                                        .reversed())
                        .skip(1)
                        .findFirst()
                        .orElse(null);

        System.out.println(
                "Second Highest Salary Employee : "
                        + secondHighestEmployee);
    }
}