package com.example.interview_preparation;

import java.util.ArrayList;
import java.util.List;

public  class  Main1 {
    public static void main(String[] args) {
    Anuj a= new Anuj(101,"A");
    System.out.println(a.getId());
    System.out.println(a.getName());

        List<String> l = new ArrayList<>();
        l.add("Java");



        Anu a1 = new Anu(l);
        a1.getSkills().add("Kafka");
        System.out.println(a1.getSkills());
        System.out.println(l);
        l= new ArrayList<>();

        Employee2 employee =
                new Employee2.Builder()
                        .id(101)
                        .name("Anuj")
                        .skill("Java")
                        .build();

        System.out.println(employee);


    }
}
