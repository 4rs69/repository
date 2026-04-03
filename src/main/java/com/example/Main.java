package com.example;

public class Main {

    public static void main(String[] args) {

        MyStringBuilder builder = new MyStringBuilder();
        builder.append("hello");
        builder.append(" java");
        System.out.println(builder);
        builder.undo();
        System.out.println(builder);

        MyStringBuilder builder2 = new MyStringBuilder("Hello");
        builder2.append(" world");
        builder2.append(" java");
        System.out.println(builder2);
        builder2.undo();
        System.out.println(builder2);
    }
}
