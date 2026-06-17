package com.example.interview_preparation;

public class StringExample {
    public static void main(String[] args) {
        String str="java";
        System.out.println("Before : "+ System.identityHashCode(str));


        str= str.concat("17");

        System.out.println("After : " + System.identityHashCode(str));

        System.out.println(str);
    }

}
