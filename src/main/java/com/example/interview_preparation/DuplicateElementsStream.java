package com.example.interview_preparation;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class DuplicateElementsStream {

    public static void main(String[] args) {

        int[] numbers = {1,2,3,2,4,1};

        Set<Integer> seen = new HashSet<>();

        Set<Integer> duplicates =
                Arrays.stream(numbers)
                        .boxed()
                        .filter(num -> !seen.add(num))
                        .collect(Collectors.toSet());

        System.out.println(duplicates);
    }
}