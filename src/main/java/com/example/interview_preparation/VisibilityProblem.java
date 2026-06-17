package com.example.interview_preparation;

public class VisibilityProblem {

    private static boolean flag = true;

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {

            while(flag) {
            }

            System.out.println("Stopped");
        });

        t1.start();

        try {
            Thread.sleep(2000);
        } catch (Exception e) {
        }

        flag = false;

        System.out.println("Flag Updated");
    }
}