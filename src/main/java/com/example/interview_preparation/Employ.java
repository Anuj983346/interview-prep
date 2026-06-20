package com.example.interview_preparation;

import lombok.Getter;

public class Employ {
    @Getter
    private  final int id;
    private  final  String name;

    public  Employ(int id, String name){
        this.id = id;
        this.name = name;
    }

    public  String getName(){
        return  name;
    }

}
