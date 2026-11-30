package com.github.sjl.loggers.log;

import com.github.sjl.loggers.levels.LoggerLevel;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class MultipleStringLog extends GenericLog {
    private final List<String> messages;

    public MultipleStringLog(Collection<String> messages, LoggerLevel level) {
        super(level);
        this.messages = new ArrayList<>(messages);
    }

    public MultipleStringLog(String[] messages, LoggerLevel level) {
        super(level);
        this.messages = Arrays.stream(messages).toList();
    }

    @Override
    protected String buildMessage() {
        return String.join(System.lineSeparator(), messages);
    }
}
