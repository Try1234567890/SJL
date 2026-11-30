package com.github.sjl.loggers;

import com.github.sjl.handlers.LoggerWriter;
import com.github.sjl.loggers.levels.Level;
import com.github.sjl.loggers.levels.Levels;
import com.github.sjl.loggers.levels.LoggerLevel;
import com.github.sjl.loggers.log.GenericLog;
import com.github.sjl.loggers.log.MultipleStringLog;
import com.github.sjl.loggers.log.StringLog;
import com.github.utilities.ExceptionsUtils;
import com.github.utilities.preconditions.Preconditions;

import java.util.*;

public class BaseLogger implements Logger {
    private final Map<Level, LoggerLevel> knownLevels = new HashMap<>(Map.of(
            Levels.INFO, new LoggerLevel(this, Levels.INFO),
            Levels.WARN, new LoggerLevel(this, Levels.WARN),
            Levels.ERROR, new LoggerLevel(this, Levels.ERROR),
            Levels.FATAL, new LoggerLevel(this, Levels.FATAL),
            Levels.DEBUG, new LoggerLevel(this, Levels.DEBUG)
    ));
    private final String name;
    private final Set<LoggerWriter> handlers;
    private final Set<LoggerLevel> enabledLevels;
    private LoggerConfiguration configuration;

    public BaseLogger(String name, Set<LoggerWriter> handlers) {
        this.name = Preconditions.notEmptyArgument(name, "name");
        this.handlers = Preconditions.notNullWithDefault(handlers, HashSet::new);
        this.enabledLevels = new HashSet<>(knownLevels.values());
        this.configuration = new LoggerConfiguration();
    }


    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public Set<LoggerWriter> getHandlers() {
        return handlers;
    }

    @Override
    public Logger newHandler(LoggerWriter handler) {
        this.handlers.add(Preconditions.notNullArgument(handler, "handler"));
        return this;
    }

    @Override
    public Logger removeHandler(LoggerWriter handler) {
        this.handlers.remove(Preconditions.notNullArgument(handler, "handler"));
        return this;
    }

    @Override
    public Logger enable(Level level) {
        LoggerLevel loggerLevel = getAndSaveIfNotKnown(Preconditions.notNullArgument(level, "level"));
        this.enabledLevels.add(new LoggerLevel(this, loggerLevel));
        return this;
    }

    @Override
    public Logger disable(Level level) {
        LoggerLevel loggerLevel = getAndSaveIfNotKnown(Preconditions.notNullArgument(level, "level"));
        this.enabledLevels.removeIf(lvl -> lvl.equals(loggerLevel));
        return this;
    }

    @Override
    public boolean isDisabled(Level level) {
        return !isEnabled(level);
    }

    @Override
    public boolean isEnabled(Level level) {
        LoggerLevel loggerLevel = getAndSaveIfNotKnown(Preconditions.notNullArgument(level, "level"));
        for (LoggerLevel lvl : enabledLevels) {
            if (lvl.equals(loggerLevel)) return true;
        }
        return false;
    }

    private LoggerLevel getAndSaveIfNotKnown(Level level) {
        for (LoggerLevel lvl : enabledLevels) {
            if (lvl.equals(level)) return lvl;
        }
        LoggerLevel newLevel = new LoggerLevel(this, level);
        this.knownLevels.put(level, newLevel);
        return newLevel;
    }

    @Override
    public LoggerConfiguration getConfiguration() {
        return configuration;
    }

    @Override
    public void setConfiguration(LoggerConfiguration newConfiguration) {
        this.configuration = Preconditions.notNullWithDefault(newConfiguration, LoggerConfiguration::new);
    }

    @Override
    public void log(GenericLog log) {
        if (isDisabled(log.getLevel())) return;
        for (LoggerWriter handler : handlers) {
            handler.wrote(log);
        }
    }

    @Override
    public void log(Level level, Object value) {
        if (isDisabled(level)) return;
        if (value == null) value = "null";
        log(level, value.toString());
    }

    @Override
    public void log(Level level, Throwable value) {
        if (isDisabled(level)) return;
        log(level, value == null ? "" : ExceptionsUtils.toString(value));
    }

    @Override
    public void log(Level level, String message) {
        if (isDisabled(level)) return;
        log(new StringLog(message, getAndSaveIfNotKnown(level)));
    }

    @Override
    public void log(Level level, String... messages) {
        if (isDisabled(level)) return;
        log(new MultipleStringLog(messages, getAndSaveIfNotKnown(level)));
    }

    @Override
    public void log(Level level, Collection<String> messages) {
        if (isDisabled(level)) return;
        log(new MultipleStringLog(messages, getAndSaveIfNotKnown(level)));
    }

    @Override
    public void log(Level level, Throwable t, String message) {
        if (isDisabled(level)) return;
        log(new StringLog(message, getAndSaveIfNotKnown(level)).setThrowable(t));
    }

    @Override
    public void log(Level level, Throwable t, String... messages) {
        if (isDisabled(level)) return;
        log(new MultipleStringLog(messages, getAndSaveIfNotKnown(level)).setThrowable(t));
    }

    @Override
    public void log(Level level, Throwable t, Collection<String> messages) {
        if (isDisabled(level)) return;
        log(new MultipleStringLog(messages, getAndSaveIfNotKnown(level)).setThrowable(t));
    }

    @Override
    public void info(Object value) {
        log(Levels.INFO, value);
    }

    @Override
    public void info(Throwable value) {
        log(Levels.INFO, value);
    }

    @Override
    public void info(String message) {
        log(Levels.INFO, message);
    }

    @Override
    public void info(String... messages) {
        log(Levels.INFO, messages);
    }

    @Override
    public void info(Collection<String> messages) {
        log(Levels.INFO, messages);
    }

    @Override
    public void info(Throwable t, String message) {
        log(Levels.INFO, t, message);
    }

    @Override
    public void info(Throwable t, String... messages) {
        log(Levels.INFO, t, messages);
    }

    @Override
    public void info(Throwable t, Collection<String> messages) {
        log(Levels.INFO, t, messages);
    }

    @Override
    public void warn(Object value) {
        log(Levels.WARN, value);
    }

    @Override
    public void warn(Throwable value) {
        log(Levels.WARN, value);
    }

    @Override
    public void warn(String message) {
        log(Levels.WARN, message);
    }

    @Override
    public void warn(String... messages) {
        log(Levels.WARN, messages);
    }

    @Override
    public void warn(Collection<String> messages) {
        log(Levels.WARN, messages);
    }

    @Override
    public void warn(Throwable t, String message) {
        log(Levels.WARN, t, message);
    }

    @Override
    public void warn(Throwable t, String... messages) {
        log(Levels.WARN, t, messages);
    }

    @Override
    public void warn(Throwable t, Collection<String> messages) {
        log(Levels.WARN, t, messages);
    }

    @Override
    public void error(Object value) {
        log(Levels.ERROR, value);
    }

    @Override
    public void error(Throwable value) {
        log(Levels.ERROR, value);
    }

    @Override
    public void error(String message) {
        log(Levels.ERROR, message);
    }

    @Override
    public void error(String... messages) {
        log(Levels.ERROR, messages);
    }

    @Override
    public void error(Collection<String> messages) {
        log(Levels.ERROR, messages);
    }

    @Override
    public void error(Throwable t, String message) {
        log(Levels.ERROR, t, message);
    }

    @Override
    public void error(Throwable t, String... messages) {
        log(Levels.ERROR, t, messages);
    }

    @Override
    public void error(Throwable t, Collection<String> messages) {
        log(Levels.ERROR, t, messages);
    }

    @Override
    public void fatal(Object value) {
        log(Levels.FATAL, value);
    }

    @Override
    public void fatal(Throwable value) {
        log(Levels.FATAL, value);
    }

    @Override
    public void fatal(String message) {
        log(Levels.FATAL, message);
    }

    @Override
    public void fatal(String... messages) {
        log(Levels.FATAL, messages);
    }

    @Override
    public void fatal(Collection<String> messages) {
        log(Levels.FATAL, messages);
    }

    @Override
    public void fatal(Throwable t, String message) {
        log(Levels.FATAL, t, message);
    }

    @Override
    public void fatal(Throwable t, String... messages) {
        log(Levels.FATAL, t, messages);
    }

    @Override
    public void fatal(Throwable t, Collection<String> messages) {
        log(Levels.FATAL, t, messages);
    }

    @Override
    public void debug(Object value) {
        log(Levels.DEBUG, value);
    }

    @Override
    public void debug(Throwable value) {
        log(Levels.DEBUG, value);
    }

    @Override
    public void debug(String message) {
        log(Levels.DEBUG, message);
    }

    @Override
    public void debug(String... messages) {
        log(Levels.DEBUG, messages);
    }

    @Override
    public void debug(Collection<String> messages) {
        log(Levels.DEBUG, messages);
    }

    @Override
    public void debug(Throwable t, String message) {
        log(Levels.DEBUG, t, message);
    }

    @Override
    public void debug(Throwable t, String... messages) {
        log(Levels.DEBUG, t, messages);
    }

    @Override
    public void debug(Throwable t, Collection<String> messages) {
        log(Levels.DEBUG, t, messages);
    }

    @Override
    public LoggerLevel atLevel(Level level) {
        return getAndSaveIfNotKnown(level);
    }

    @Override
    public LoggerLevel atInfo() {
        return getAndSaveIfNotKnown(Levels.INFO);
    }

    @Override
    public LoggerLevel atWarn() {
        return getAndSaveIfNotKnown(Levels.WARN);
    }

    @Override
    public LoggerLevel atError() {
        return getAndSaveIfNotKnown(Levels.ERROR);
    }

    @Override
    public LoggerLevel atFatal() {
        return getAndSaveIfNotKnown(Levels.FATAL);
    }

    @Override
    public LoggerLevel atDebug() {
        return getAndSaveIfNotKnown(Levels.DEBUG);
    }
}
