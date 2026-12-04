package com.fizzbuzz.project;

public class FizzBuzz {
    // Fizz
    public static boolean isFizz(int n) {
            return n % 3 == 0;
    }

    // convert
    public static String convert(int n) {

        if (isFizz(n)) {
            return "Fizz";
        }

        return String.valueOf(n);
    }

}
