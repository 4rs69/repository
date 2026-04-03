package com.example;

import java.util.Stack;

public class MyStringBuilder {

    private final Stack<String> history = new Stack<>();
    private final StringBuilder builder;

    public MyStringBuilder() {
        this.builder = new StringBuilder();
        saveSnapshot();
    }

    public MyStringBuilder(String text) {
        this.builder = new StringBuilder(text);
        saveSnapshot();
    }

    public void undo() {
        if (history.isEmpty()) {
            throw new IllegalStateException("Нечего отменять");
        }
        String previousState = history.pop();
        builder.delete(0, builder.length());
        builder.append(previousState);
    }

    public void append(String text) {
        saveSnapshot();
        builder.append(text);
    }

    private void saveSnapshot() {
        history.push(builder.toString());
    }

    @Override
    public String toString() {
        return builder.toString();
    }
}
