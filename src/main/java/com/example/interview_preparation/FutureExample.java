package com.example.interview_preparation;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FutureExample {

    public static void main(String[] args) throws  Exception {
        ExecutorService service= Executors.newFixedThreadPool(1);

        Future<String> future= service.submit(() -> {
            Thread.sleep(3000);
            return "Employee saved";
        });

        System.out.println("Waiting for Result...");

        String r= future.get();

        System.out.println(r);
        service.shutdown();
    }
}
