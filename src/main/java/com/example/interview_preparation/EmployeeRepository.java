package com.example.interview_preparation;

import com.example.interview_preparation.Employee;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeRepository {

    public void save(Employee employee) {

        System.out.println(
                "Employee Saved : "
                        + employee.getName());
    }
}