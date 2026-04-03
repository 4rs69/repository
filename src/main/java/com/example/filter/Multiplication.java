package com.example.filter;

public class Multiplication implements Filter<Integer> {

    private final int multiplier;

    public Multiplication(int multiplier) {
        this.multiplier = multiplier;
    }

    @Override
    public Integer apply(Integer o) {
        return o * multiplier;
    }
}
