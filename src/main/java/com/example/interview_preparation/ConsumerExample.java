package com.example.interview_preparation;

import java.util.function.Consumer;

public class ConsumerExample {

    public static void main(String[] args) {
        Consumer<String> newConsumer= name -> System.out.println(
                "Emp name :"+ name);
        newConsumer.accept("Anuj");
    }
}
