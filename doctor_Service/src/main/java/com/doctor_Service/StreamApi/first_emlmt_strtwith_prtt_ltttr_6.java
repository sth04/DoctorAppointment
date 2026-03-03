package com.doctor_Service.StreamApi;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class first_emlmt_strtwith_prtt_ltttr_6 {
    public static void main(String[] args) {
        List<String> fruits= Arrays.asList("apple","pineapple","bananan","kiwi","apple","perry");
        Optional<String> z = fruits.stream().filter(str -> str.startsWith("z")).findFirst();
        System.out.println(z.get());
    }
}
