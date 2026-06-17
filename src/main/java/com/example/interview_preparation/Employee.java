package com.example.interview_preparation;

import lombok.Getter;

@Getter
public class Employee {

    private Long id;
    private String name;
    private Double salary;

    public Employee() {
    }

    public Employee(Long id,
                    String name,
                    Double salary) {

        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }
}