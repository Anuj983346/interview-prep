package com.example.interview_preparation;

import java.time.LocalDate;

public class PersonDemo {

    public static void main(String[] args) {

        Emp1 employee =
                new Emp1(
                        "Anuj",
                        28,
                        LocalDate.of(1998,1,1),
                        "Jaipur");

        employee.drive();

        employee.manageTeam();
    }
}