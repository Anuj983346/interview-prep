package com.example.interview_preparation;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapExample {
    public static void main(String[] args)  throws InterruptedException{

        Map<Integer,String> map = new ConcurrentHashMap<>();
        Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 1000; i++) {
                map.put(i, "Thread1-" + i);
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 1001; i <= 2000; i++) {
                map.put(i, "Thread2-" + i);
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Expected Size : 2000");
        System.out.println("Actual Size   : " + map.size());
    }
}


