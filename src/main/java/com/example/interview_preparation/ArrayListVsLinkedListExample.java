package com.example.interview_preparation;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ArrayListVsLinkedListExample {

    public static void main(String[] args) {

        List<String> arrayList = new ArrayList<>();

        arrayList.add("Java");
        arrayList.add("Spring");
        arrayList.add("Kafka");

        System.out.println(
                "ArrayList Element : "
                        + arrayList.get(1));

        List<String> linkedList =
                new LinkedList<>();

        linkedList.add("Java");
        linkedList.add("Spring");
        linkedList.add("Kafka");

        System.out.println(
                "LinkedList Element : "
                        + linkedList.get(1));
    }
}