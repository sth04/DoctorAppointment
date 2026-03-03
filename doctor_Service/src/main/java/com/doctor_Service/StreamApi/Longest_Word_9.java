package com.doctor_Service.StreamApi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Longest_Word_9 {
    public static void main(String[] args) {
        List<String> fruits= Arrays.asList("apple","pineapple","bananan","kiwi","apple","perry","try");
        Optional<String> max = fruits.stream().max(Comparator.comparing(String::length));
        if(max.isPresent())
        {
            System.out.println(max.get());
        }
    }
}
