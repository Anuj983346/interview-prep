package com.example.interview_preparation;

import java.util.function.Predicate;

public class PredicateExample {
    public static void main(String[] args) {

        Predicate<Integer> predicate= number -> number>10;
        System.out.println(predicate.test(15));
    }
}
