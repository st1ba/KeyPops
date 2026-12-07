package com.keypops.model;

public enum KeyboardFormat {
    ANSI("ANSI"),
    ISO("ISO");

    private final String label;

    KeyboardFormat(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
