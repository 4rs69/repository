package com.example;

import java.util.Map;

public class Main {

    public static void main(String[] args) {

        CountOfElements countOfElements = new CountOfElements();

        Integer[] numbers = {151, 152, 264784, 1531, 14, 151, 152};
        System.out.println(countOfElements.countingNumberRepetitions(numbers));

        String[] strings = {"a", "b", "a", "c", "a", "d", "a"};
        System.out.println(countOfElements.countingNumberRepetitions(strings));

        Double[] arr3 = {};
        System.out.println(countOfElements.countingNumberRepetitions(arr3));

        Integer[] arr5 = {7, 7, 7, 7, 7};
        System.out.println(countOfElements.countingNumberRepetitions(arr5));
    }
}
