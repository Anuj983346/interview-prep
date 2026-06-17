package com.example.interview_preparation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class EmployeeService {


    private final EmployeeRepository employeeRepository;
    private final AuditRepository auditRepository;

    public EmployeeService(
            EmployeeRepository employeeRepository,
            AuditRepository auditRepository) {

        this.employeeRepository = employeeRepository;
        this.auditRepository = auditRepository;
    }

//    @Transa
//    public void createEmployee() {
//
//        Employee employee =
//                new Employee(
//                        101L,
//                        "Anuj",
//                        50000.0);
//
//        employeeRepository.save(employee);
//
//        auditRepository.saveAuditLog(
//                "Employee Created");
//
//        // Simulate Exception
//
//        int result = 10 / 0;
//
//        System.out.println(result);
//    }
}