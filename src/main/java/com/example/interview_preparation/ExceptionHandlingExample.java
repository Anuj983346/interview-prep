package com.example.interview_preparation;

public class ExceptionHandlingExample {

    public static void main(String[] args) {
        try{
            int result = 10/0;

            System.out.println(result);
        }
        catch (ArithmeticException e){
            System.out.println("Exception Occured: "
            + e.getMessage());
        }

        finally {
            System.out.println("Finally Block executed");
        }
    }
}
