package com.example.interview_preparation;

import java.util.HashMap;
import java.util.Map;

public class HashMapExampleA {

    public static void main(String[] args) {

        Map<Integer,String> employees = new HashMap<>();

        employees.put(101,"Anuj");
        employees.put(102,"Rahul");
        employees.put(103,"Amit");

        System.out.println(employees);

        System.out.println(employees.get(102));
    }
}