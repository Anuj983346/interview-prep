package com.example.interview_preparation;

public class StringBufferExample {

    public static void main(String[] args) {

        StringBuffer sb = new StringBuffer("Java");

        System.out.println("Before : " + System.identityHashCode(sb));

        sb.append("17");

        System.out.println("After  : " + System.identityHashCode(sb));

        System.out.println(sb);
    }
}