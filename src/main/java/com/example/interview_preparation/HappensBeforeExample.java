package com.example.interview_preparation;

public class HappensBeforeExample {

    private static volatile boolean ready = false;
    private static int number = 0;

    public static void main(String[] args) {

        Thread writer = new Thread(() -> {

            number = 42;

            ready = true;
        });

        Thread reader = new Thread(() -> {

            while(!ready) {
            }

            System.out.println(number);
        });

        writer.start();
        reader.start();
    }
}