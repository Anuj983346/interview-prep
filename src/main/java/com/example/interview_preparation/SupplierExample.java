package com.example.interview_preparation;

import java.util.function.Supplier;

public class SupplierExample {

    public static void main(String[] args) {


        Supplier<String> supplier = () -> "Java";

         System.out.println(supplier.get());
    }
}
