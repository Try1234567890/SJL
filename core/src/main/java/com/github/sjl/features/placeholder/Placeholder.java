package com.github.sjl.features.placeholder;

public abstract class Placeholder {
    private final String name;

    public Placeholder(String name) {
        this.name = name;
    }

    public String name() {
        return name;
    }

    public abstract String value();
}
