package com.example.interview_preparation;

public class CustomExceptionExample {

    static  class  InvalidAgeException extends  RuntimeException{
        public  InvalidAgeException(String message){
            super( message);
        }
    }

    public  static  void  validateAge(int age) {
        if (age > 18) {
            throw new InvalidAgeException("Age should be greater than or equal to 18");
        }
        System.out.println("Eligible for voting");
    }
    public static void main(String[] args) {
 try {
     validateAge(15);

        }
 catch (InvalidAgeException e){

     System.out.println(
             "Custom Exception Caught : "
                     + e.getMessage());
 }

        System.out.println("Application Continues...");
    }
}
