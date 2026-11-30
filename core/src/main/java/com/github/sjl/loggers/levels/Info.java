package com.github.sjl.loggers.levels;

import com.github.jsf.color.Color;

class Info extends BaseLevel {
    private static final Color INFO_COLOR = Color.ofARGB(100, 0, 255, 260);

    private Info() {
        super(INFO_COLOR, "[Info]", 1);
    }

    private static final class Holder {
        private static final Info INSTANCE = new Info();
    }

    public static Info get() {
        return Holder.INSTANCE;
    }
}
