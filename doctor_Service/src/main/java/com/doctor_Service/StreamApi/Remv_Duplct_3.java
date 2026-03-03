package com.doctor_Service.StreamApi;

import java.util.Arrays;
import java.util.List;

public class Remv_Duplct_3 {
    public static void main(String[] args) {
        List<String> fruits= Arrays.asList("apple","pineapple","bananan","kiwi","apple","Berry");
        fruits.stream().distinct().forEach(System.out::println);
    }
}
