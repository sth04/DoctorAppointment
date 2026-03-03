package com.doctor_Service.StreamApi;

import java.util.Arrays;
import java.util.List;

public class get_length_each_elemnt_7 {
    public static void main(String[] args) {
        List<String> fruits= Arrays.asList("apple","pineapple","bananan","kiwi","apple","perry");
        List<String> str= fruits.stream().map(s->s+":"+s.length()).toList();
        System.out.println(str);
    }
}
