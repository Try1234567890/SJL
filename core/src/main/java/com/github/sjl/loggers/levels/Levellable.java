package com.github.sjl.loggers.levels;

public interface Levellable {

    LoggerLevel atLevel(Level level);

    LoggerLevel atInfo();

    LoggerLevel atWarn();

    LoggerLevel atError();

    LoggerLevel atFatal();

    LoggerLevel atDebug();

}
