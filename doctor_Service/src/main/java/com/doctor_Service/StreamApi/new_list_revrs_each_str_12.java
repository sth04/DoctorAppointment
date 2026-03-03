package com.doctor_Service.StreamApi;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class new_list_revrs_each_str_12 {
    public static void main(String[] args) {
        List<String> fruits= Arrays.asList("binanan","bineapple","bananan","kiwi","apple","perry","try");

//        List<StringBuilder> list = fruits.stream().map(s->new StringBuilder(s).reverse()).toList();

        List<String> list = fruits.stream().map(s->new StringBuilder(s).reverse().toString()).toList();
        System.out.println(list);
    }
}
