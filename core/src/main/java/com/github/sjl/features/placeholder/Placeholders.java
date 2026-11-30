package com.github.sjl.features.placeholder;

import com.github.utilities.preconditions.Preconditions;
import com.github.utilities.registries.Registry;

public final class Placeholders extends Registry<String, Placeholder> {
    private Placeholders() {
        newValue(ThreadName.get());
    }

    private static final class Holder {
        private static final Placeholders INSTANCE = new Placeholders();
    }

    public static Placeholders getInstance() {
        return Holder.INSTANCE;
    }


    public static void register(Placeholder placeholder) {
        getInstance().newValue(placeholder);
    }

    public void newValue(Placeholder placeholder) {
        Preconditions.notNullArgument(placeholder, "placeholder");
        newValue(placeholder.name(), placeholder);
    }
}
