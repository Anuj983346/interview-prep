package com.example.interview_preparation;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(
            EmployeeService employeeService) {

        this.employeeService = employeeService;
    }

//    @GetMapping("/employee")
//    public String createEmployee() {
//
//        employeeService.createEmployee();
//
//        return "Employee Created";
//    }
}