package com.github.sjl.loggers.levels;

import com.github.jsf.color.Color;

class Fatal extends BaseLevel {
    private static final Color FATAL_COLOR = Color.ofARGB(100, 45, 0, 112);

    private Fatal() {
        super(FATAL_COLOR, "[Fatal]", 4);
    }

    private static final class Holder {
        private static final Fatal INSTANCE = new Fatal();
    }

    public static Fatal get() {
        return Holder.INSTANCE;
    }
}
