package com.github.sjl.loggers.log.placeholders;

import com.github.sjl.features.placeholder.Placeholder;
import com.github.sjl.loggers.log.GenericLog;
import com.github.utilities.preconditions.Preconditions;

public class LogMessage extends Placeholder {
    private final GenericLog log;

    public LogMessage(GenericLog log) {
        super("message");
        this.log = Preconditions.notNullArgument(log, "log");
    }

    @Override
    public String value() {
        return log.getMessage();
    }
}
