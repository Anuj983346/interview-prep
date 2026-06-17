package com.example.interview_preparation;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ReverseStringStream {

    public static void main(String[] args) {

        String input = "Java";

        List<String> chars =
                Arrays.asList(input.split(""));

        Collections.reverse(chars);

        System.out.println(
                String.join("", chars));
    }
}