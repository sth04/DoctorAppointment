package com.doctor_Service.StreamApi;

import java.util.Arrays;
import java.util.List;

public class length_grtr_5_and_Count_2 {
    public static void main(String[] args) {
        List<String> fruits= Arrays.asList("apple","pineapple","bananan","kiwi","berr");
          fruits.stream().filter(str -> str.length() > 5).forEach(s-> System.out.println(s+" : "+s.length()));

    }


}
