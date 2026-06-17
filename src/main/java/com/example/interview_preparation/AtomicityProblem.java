package com.example.interview_preparation;

import java.util.concurrent.atomic.AtomicInteger;

public class AtomicityProblem {

    static int count = 0;

    public static void main(String[] args) throws Exception {

        AtomicInteger count = new AtomicInteger();
        Thread t1 = new Thread(() -> {
            for(int i=0;i<10000;i++) {
                count.incrementAndGet();
            }
        });

        Thread t2 = new Thread(() -> {
            for(int i=0;i<10000;i++) {
                count.incrementAndGet();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(count);
    }
}