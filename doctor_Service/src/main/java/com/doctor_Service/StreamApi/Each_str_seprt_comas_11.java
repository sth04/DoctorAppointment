package com.doctor_Service.StreamApi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Each_str_seprt_comas_11 {
    public static void main(String[] args) {
        List<String> fruits= Arrays.asList("ppl","pineapple","bananan","kiwi","apple","perry","try");
        String collect = fruits.stream().collect(Collectors.joining(","));
        System.out.println(collect);

    }
}
