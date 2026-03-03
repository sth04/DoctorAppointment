package com.doctor_Service.StreamApi;

import java.util.Arrays;
import java.util.List;

public class Having_vowels_10 {
    public static void main(String[] args) {
        List<String> fruits= Arrays.asList("ppl","pineapple","bananan","kiwi","apple","perry","try");
        fruits.stream().filter(s->!s.matches(".*[aeiou].*")).forEach(System.out::println);
    }
}
