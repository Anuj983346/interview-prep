package com.example.interview_preparation;

public class StringBuilderExample {

    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        System.out.println("Before : "+ System.identityHashCode(sb));

        sb.append("17");

        System.out.println("After : " + System.identityHashCode(sb));

        System.out.println(sb);
    }
}
