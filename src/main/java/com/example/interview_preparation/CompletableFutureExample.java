package com.example.interview_preparation;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureExample {

    public static void main(String[] args) {

        CompletableFuture<String> future =
                CompletableFuture.supplyAsync(() -> {

                    try {

                        Thread.sleep(3000);

                    } catch(Exception e) {
                    }

                    return "Employee Saved";
                });

        future.thenAccept(
                System.out::println);

        System.out.println(
                "Main Thread Continues");

        future.join();
    }
}