package com.github.sjl.loggers.levels;

import com.github.jsf.color.Color;

class Debug extends BaseLevel {
    private static final Color DEBUG_COLOR = Color.ofARGB(100, 0, 85, 141);

    private Debug() {
        super(DEBUG_COLOR, "[Debug]", 0);
    }

    private static final class Holder {
        private static final Debug INSTANCE = new Debug();
    }

    public static Debug get() {
        return Holder.INSTANCE;
    }
}
