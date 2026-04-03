package com.example.filter;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        ArrayTransformer transformer = new ArrayTransformer();
        Integer[] arrayIntegers = new Integer[]{1, 2, 4, 6, 8, 9, 9, 21, 1};

        Multiplication multiplication = new Multiplication(5);

        System.out.println(Arrays.toString(transformer.filter(arrayIntegers, multiplication)));
    }
}
