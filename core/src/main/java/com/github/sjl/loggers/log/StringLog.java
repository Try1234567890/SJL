package com.github.sjl.loggers.log;

import com.github.sjl.loggers.levels.LoggerLevel;

public class StringLog extends GenericLog {
    private final String message;

    public StringLog(String message, LoggerLevel level) {
        super(level);
        this.message = message;
    }

    @Override
    protected String buildMessage() {
        return message;
    }
}
