package com.example.interview_preparation;

import java.time.LocalDate;

public class Emp1  extends  Person implements  Driver, Manager{
    public Emp1(String anuj, int i, LocalDate of, String jaipur) {
        super();
    }

    @Override
    public void drive() {
        System.out.println(getName() + "is driving");
    }

    @Override
    public void manageTeam() {
        System.out.println(getName() + "is managing team");

    }
}
