package com.doctor_Service.StreamApi;

import java.util.Arrays;
import java.util.List;

public class having_Prtculr_word_4 {
    public static void main(String[] args) {
        List<String> fruits= Arrays.asList("apple","pineapple","bananan","kiwi","apple","Berry");
        fruits.stream().filter(str->str.contains("Berry"))
                .forEach(str-> System.out.println(str));

    }
}
