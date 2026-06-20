package com.example.interview_preparation;

public class RunnableCallableDemo {

    public static void main(String[] args) {
        Runnable runnable= () -> {
            System.out.println(
                    Thread.currentThread().getName() + " -> Runnable Task Executed"
            );

        };

        Thread thread = new Thread(runnable);
        thread.start();
    }
}
