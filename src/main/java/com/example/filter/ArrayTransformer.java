package com.example.filter;

import java.util.Arrays;

public class ArrayTransformer {

    public <T> T[] filter(T[] array, Filter<T> filter) {
        int length = array.length;

        T[] result = Arrays.copyOf(array, length);
        for (int i = 0; i < length; i++) {
            result[i] = filter.apply(array[i]);
        }
        return result;
    }


}
