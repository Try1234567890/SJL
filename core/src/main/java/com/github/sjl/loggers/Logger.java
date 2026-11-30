package com.github.sjl.loggers;

import com.github.sjl.configuration.Configurable;
import com.github.sjl.handlers.LoggerWriter;
import com.github.sjl.loggers.levels.Level;
import com.github.sjl.loggers.levels.Levellable;

import java.util.Set;

public interface Logger extends Configurable<LoggerConfiguration>, Levellable, Logs {

    String getName();

    Set<LoggerWriter> getHandlers();

    Logger newHandler(LoggerWriter handler);

    Logger removeHandler(LoggerWriter handler);

    Logger enable(Level level);

    Logger disable(Level level);

    boolean isEnabled(Level level);

    boolean isDisabled(Level level);
}
