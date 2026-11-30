package com.github.sjl.loggers.log.placeholders;

import com.github.sjl.features.placeholder.Placeholder;
import com.github.sjl.loggers.log.GenericLog;
import com.github.utilities.preconditions.Preconditions;

import java.time.format.DateTimeFormatter;

public class LogDatetime extends Placeholder {
    private final GenericLog log;

    public LogDatetime(GenericLog log) {
        super("datetime");
        this.log = Preconditions.notNullArgument(log, "log");
    }

    @Override
    public String value() {
        DateTimeFormatter formatter = log.getLoggerConfiguration().getDateTimeFormatter();
        return log.getDateTime().format(formatter);
    }
}
