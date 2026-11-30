package com.github.sjl.loggers.levels;

import com.github.jsf.color.Color;
import com.github.utilities.preconditions.Preconditions;

public class BaseLevel implements Level {
    private final Color color;
    private final String prefix;
    private final int weight;

    public BaseLevel(Color color, String prefix, int weight) {
        this.color = color;
        this.prefix = Preconditions.notNullWithDefault(prefix, "");
        this.weight = weight;
        Levels.getInstance().newValue(getClass(), this);
    }

    public Color getColor() {
        return color;
    }

    public String getPrefix() {
        return prefix;
    }

    public int getWeight() {
        return weight;
    }
}
