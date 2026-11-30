package com.github.sjl.loggers.levels;

import com.github.jsf.color.Color;
import com.github.sjl.loggers.Logger;
import com.github.sjl.loggers.Logs;
import com.github.sjl.loggers.log.GenericLog;
import com.github.utilities.preconditions.Preconditions;

import java.util.Collection;

public class LoggerLevel implements Level, Levellable, Logs {
    private final Logger logger;
    private final Level level;
    private boolean enabled;

    public LoggerLevel(Logger logger, Level level) {
        this.logger = Preconditions.notNullArgument(logger, "logger");
        this.level = Preconditions.notNullArgument(level, "level");
        this.enabled = logger.isEnabled(level);
    }

    public Logger getLogger() {
        return logger;
    }

    public boolean isEnabled() {
        return enabled && logger.isEnabled(level);
    }

    public boolean isStrictlyEnabled() {
        return enabled;
    }

    public LoggerLevel strictlyEnable() {
        return setStrictlyEnabled(true);
    }

    public LoggerLevel strictlyDisable() {
        return setStrictlyEnabled(false);
    }

    public LoggerLevel setStrictlyEnabled(boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    @Override
    public LoggerLevel atLevel(Level level) {
        return logger.atLevel(level);
    }

    @Override
    public LoggerLevel atInfo() {
        return logger.atInfo();
    }

    @Override
    public LoggerLevel atWarn() {
        return logger.atWarn();
    }

    @Override
    public LoggerLevel atError() {
        return logger.atError();
    }

    @Override
    public LoggerLevel atFatal() {
        return logger.atFatal();
    }

    @Override
    public LoggerLevel atDebug() {
        return logger.atDebug();
    }

    @Override
    public Color getColor() {
        return level.getColor();
    }

    @Override
    public String getPrefix() {
        return level.getPrefix();
    }

    @Override
    public int getWeight() {
        return level.getWeight();
    }

    @Override
    public void log(GenericLog log) {
        logger.log(log);
    }

    @Override
    public void log(Level level, Object value) {
        logger.log(level, value);
    }

    @Override
    public void log(Level level, Throwable value) {
        logger.log(level, value);
    }

    @Override
    public void log(Level level, String message) {
        logger.log(level, message);
    }

    @Override
    public void log(Level level, String... messages) {
        logger.log(level, messages);
    }

    @Override
    public void log(Level level, Collection<String> messages) {
        logger.log(level, messages);
    }

    @Override
    public void log(Level level, Throwable t, String message) {
        logger.log(level, t, message);
    }

    @Override
    public void log(Level level, Throwable t, String... messages) {
        logger.log(level, t, messages);
    }

    @Override
    public void log(Level level, Throwable t, Collection<String> messages) {
        logger.log(level, t, messages);
    }

    @Override
    public void info(Object value) {
        logger.info(value);
    }

    @Override
    public void info(Throwable value) {
        logger.info(value);
    }

    @Override
    public void info(String message) {
        logger.info(message);
    }

    @Override
    public void info(String... messages) {
        logger.info(messages);
    }

    @Override
    public void info(Collection<String> messages) {
        logger.info(messages);
    }

    @Override
    public void info(Throwable t, String message) {
        logger.info(t, message);
    }

    @Override
    public void info(Throwable t, String... messages) {
        logger.info(t, messages);
    }

    @Override
    public void info(Throwable t, Collection<String> messages) {
        logger.info(t, messages);
    }

    @Override
    public void warn(Object value) {
        logger.warn(value);
    }

    @Override
    public void warn(Throwable value) {
        logger.warn(value);
    }

    @Override
    public void warn(String message) {
        logger.warn(message);
    }

    @Override
    public void warn(String... messages) {
        logger.warn(messages);
    }

    @Override
    public void warn(Collection<String> messages) {
        logger.warn(messages);
    }

    @Override
    public void warn(Throwable t, String message) {
        logger.warn(t, message);
    }

    @Override
    public void warn(Throwable t, String... messages) {
        logger.warn(t, messages);
    }

    @Override
    public void warn(Throwable t, Collection<String> messages) {
        logger.warn(t, messages);
    }

    @Override
    public void error(Object value) {
        logger.error(value);
    }

    @Override
    public void error(Throwable value) {
        logger.error(value);
    }

    @Override
    public void error(String message) {
        logger.error(message);
    }

    @Override
    public void error(String... messages) {
        logger.error(messages);
    }

    @Override
    public void error(Collection<String> messages) {
        logger.error(messages);
    }

    @Override
    public void error(Throwable t, String message) {
        logger.error(t, message);
    }

    @Override
    public void error(Throwable t, String... messages) {
        logger.error(t, messages);
    }

    @Override
    public void error(Throwable t, Collection<String> messages) {
        logger.error(t, messages);
    }

    @Override
    public void fatal(Object value) {
        logger.fatal(value);
    }

    @Override
    public void fatal(Throwable value) {
        logger.fatal(value);
    }

    @Override
    public void fatal(String message) {
        logger.fatal(message);
    }

    @Override
    public void fatal(String... messages) {
        logger.fatal(messages);
    }

    @Override
    public void fatal(Collection<String> messages) {
        logger.fatal(messages);
    }

    @Override
    public void fatal(Throwable t, String message) {
        logger.fatal(t, message);
    }

    @Override
    public void fatal(Throwable t, String... messages) {
        logger.fatal(t, messages);
    }

    @Override
    public void fatal(Throwable t, Collection<String> messages) {
        logger.fatal(t, messages);
    }

    @Override
    public void debug(Object value) {
        logger.debug(value);
    }

    @Override
    public void debug(Throwable value) {
        logger.debug(value);
    }

    @Override
    public void debug(String message) {
        logger.debug(message);
    }

    @Override
    public void debug(String... messages) {
        logger.debug(messages);
    }

    @Override
    public void debug(Collection<String> messages) {
        logger.debug(messages);
    }

    @Override
    public void debug(Throwable t, String message) {
        logger.debug(t, message);
    }

    @Override
    public void debug(Throwable t, String... messages) {
        logger.debug(t, messages);
    }

    @Override
    public void debug(Throwable t, Collection<String> messages) {
        logger.debug(t, messages);
    }
}
