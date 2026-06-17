package com.example.interview_preparation;


import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class BeanLifecycleExample {

    public  BeanLifecycleExample(){
        System.out.println("1. Constructor called");
    }

    @PostConstruct
    public  void  init(){
        System.out.println("2. PostConstruct Called");
    }

    @PreDestroy
    public  void  destroy(){
        System.out.println(
                "3. PreDestroy Called");
    }
}
