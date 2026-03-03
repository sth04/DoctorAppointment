package com.doctor_Service.StreamApi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Sort_base_length_8 {
    public static void main(String[] args) {
        List<String> fruits= Arrays.asList("apple","pineapple","bananan","kiwi","apple","perry");
        fruits.stream().sorted(Comparator.comparing( String::length).reversed()).forEach(System.out::println);
    }
}
