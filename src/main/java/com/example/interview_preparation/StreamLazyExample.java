package com.example.interview_preparation;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamLazyExample {
    public static void main(String[] args) {
        List<String> names = Arrays.asList(
                "Anuj",
                "Rahul"
                ,"Anu"
        );

        names.stream().filter(name ->
        {
            System.out.println("Filtering : " + name);
            return name.startsWith("A");
        }).toList();



    }
}
