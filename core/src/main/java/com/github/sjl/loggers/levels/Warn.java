package com.github.sjl.loggers.levels;


import com.github.jsf.color.Color;

class Warn extends BaseLevel {
    private static final Color WARN_COLOR = Color.ofARGB(100, 180, 180, 0);

    private Warn() {
        super(WARN_COLOR, "[Warn]", 2);
    }

    private static final class Holder {
        private static final Warn INSTANCE = new Warn();
    }

    public static Warn get() {
        return Holder.INSTANCE;
    }

}
