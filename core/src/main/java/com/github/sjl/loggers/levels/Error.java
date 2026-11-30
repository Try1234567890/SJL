package com.github.sjl.loggers.levels;

import com.github.jsf.color.Color;

class Error extends BaseLevel {
    private static final Color ERROR_COLOR = Color.ofARGB(100, 255, 0, 0);

    private Error() {
        super(ERROR_COLOR, "[Error]", 3);
    }

    private static final class Holder {
        private static final Error INSTANCE = new Error();
    }

    public static Error get() {
        return Holder.INSTANCE;
    }
}
