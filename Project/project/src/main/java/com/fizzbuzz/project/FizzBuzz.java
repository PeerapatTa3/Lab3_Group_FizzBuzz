package com.fizzbuzz.project;

public class FizzBuzz {
    // Fizz
    public static boolean isFizz(int n) {
            return n % 3 == 0;
    }
    public static boolean isBuzz(int n){
        return n%5 == 0;
    }
    public static boolean isFizzBuzz(int n) {
        return n % 15 == 0;
    }

    // convert
    public static String convert(int n) {
        if (isFizzBuzz(n)) {
            return "FizzBuzz";
        }
        if (isFizz(n)) {
            return "Fizz";
        }
        if (isBuzz(n)) {
            return "Buzz";
        }

        return String.valueOf(n);
    }

}
