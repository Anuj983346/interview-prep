package com.example.interview_preparation;

public class StringBuilderThreadExample {

    public static void main(String[] args) throws InterruptedException {

        StringBuilder sb = new StringBuilder();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                sb.append("A");
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                sb.append("B");
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Expected Length : 20000");
        System.out.println("Actual Length   : " + sb.length());
    }
}