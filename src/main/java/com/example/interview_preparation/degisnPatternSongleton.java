package com.example.interview_preparation;

public class degisnPatternSongleton {

    private static Singleton instance;
    private void Singleton(){

    }

    private  static Singleton getInstance(){
        if(instance == null){
            instance = new Singleton();
        }
        return instance;
    }

    public  void  display()
    {
        System.out.println("Singleton Object");
    }
}
