package com.fizzbuzz.project;


import java.util.ArrayList;
import java.util.List;

public class Main {
    
    public static List<String> range(int from, int to) {
        List<String> out = new ArrayList<>();
        FizzBuzz fizzBuzz = new FizzBuzz();
        for (int i = from; i <= to; i++) {
            out.add(fizzBuzz.convert(i));
        }
        return out;
    }
 
    public static void main(String[] args) {
        range(1, 100).forEach(System.out::println);
    }
}
