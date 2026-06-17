package com.example.interview_preparation;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeatingCharacterExample {

    public static void main(String[] args) {
        String input = "swiss";

        Character result = input.chars()
                .mapToObj(ch -> (char) ch)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap :: new,
                        Collectors.counting()
                ))
                .entrySet().stream().filter(e -> e.getValue() ==1)
                .map(Map.Entry::getKey)
                .findFirst().orElse(null);


        System.out.println(result);
    }

}


