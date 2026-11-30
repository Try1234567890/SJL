package com.github.sjl.loggers.levels;

import com.github.jsf.color.Color;

public interface Level {

    Color getColor();

    String getPrefix();

    int getWeight();

}
