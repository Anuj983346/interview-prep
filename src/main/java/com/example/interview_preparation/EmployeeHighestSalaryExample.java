package com.example.interview_preparation;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class EmployeeHighestSalaryExample {

    private Long id;
    private String name;
    private Double salary;

    public EmployeeHighestSalaryExample(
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

        List<EmployeeHighestSalaryExample> employees =
                Arrays.asList(

                        new EmployeeHighestSalaryExample(
                                101L,
                                "Anuj",
                                50000.0),

                        new EmployeeHighestSalaryExample(
                                102L,
                                "Rahul",
                                70000.0),

                        new EmployeeHighestSalaryExample(
                                103L,
                                "Amit",
                                90000.0),

                        new EmployeeHighestSalaryExample(
                                104L,
                                "Mohit",
                                60000.0)
                );

        EmployeeHighestSalaryExample highestSalaryEmployee =
                employees.stream()
                        .max(
                                Comparator.comparing(
                                        EmployeeHighestSalaryExample::getSalary))
                        .orElse(null);

        System.out.println(
                "Highest Salary Employee : "
                        + highestSalaryEmployee);
    }
}