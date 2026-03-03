package com.doctor_Service.StreamApi;

import java.util.Arrays;
import java.util.List;

public class Upp_Sort_Print_1 {
    public static void main(String[] args) {
        List<String> fruits= Arrays.asList("apple","pineapple","bananan","kiwi","berry");
        // map->Function,  forEach->consumer
        fruits.stream().map(String::toUpperCase).sorted().forEach(str-> System.out.println(str));
    }
}
