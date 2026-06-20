package com.example.interview_preparation;

import java.util.ArrayList;
import java.util.List;
import java.util.*;

public class FailFast {
    public static void main(String[] args) {

        List<String> list = new ArrayList<>();

        list.add("Java");
        list.add("Spring");
        list.add("Kafka");

        Iterator<String> itr = list.iterator();

        while (itr.hasNext()) {
            String value = itr.next();

            if(value.equals("Spring")) {
                list.remove(value); // Modification
            }
        }
    }
}