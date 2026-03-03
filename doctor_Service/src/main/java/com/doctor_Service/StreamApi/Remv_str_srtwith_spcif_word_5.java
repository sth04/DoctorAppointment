package com.doctor_Service.StreamApi;

import java.util.Arrays;
import java.util.List;

public class Remv_str_srtwith_spcif_word_5 {
    public static void main(String[] args) {
        List<String> fruits= Arrays.asList("apple","pineapple","bananan","kiwi","apple","Berry");
        List<String> a = fruits.stream().filter(str -> !str.startsWith("a")).toList();
        System.out.println(a);
//        forEach(System.out::println);
    }
}
