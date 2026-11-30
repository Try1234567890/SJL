package com.github.sjl.loggers.levels;


import com.github.utilities.registries.Registry;
import org.jetbrains.annotations.NotNull;

public class Levels extends Registry<Class<? extends Level>, Level> {

    private Levels() {
    }

    private static final class Holder {
        private static final Levels INSTANCE = new Levels();
    }

    public static Levels getInstance() {
        return Holder.INSTANCE;
    }

    public static @NotNull Level INFO = getInstance().getValue(Info.class).orElse(Info.get());
    public static @NotNull Level WARN = getInstance().getValue(Warn.class).orElse(Warn.get());
    public static @NotNull Level ERROR = getInstance().getValue(Error.class).orElse(Error.get());
    public static @NotNull Level FATAL = getInstance().getValue(Fatal.class).orElse(Fatal.get());
    public static @NotNull Level DEBUG = getInstance().getValue(Debug.class).orElse(Debug.get());




}
