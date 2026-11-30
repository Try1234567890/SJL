package com.github.sjl.loggers.log;

import com.github.sjl.features.ColorParser;
import com.github.sjl.features.placeholder.Placeholder;
import com.github.sjl.features.placeholder.PlaceholderParser;
import com.github.sjl.loggers.Logger;
import com.github.sjl.loggers.LoggerConfiguration;
import com.github.sjl.loggers.levels.LoggerLevel;
import com.github.sjl.loggers.log.placeholders.LogDatetime;
import com.github.sjl.loggers.log.placeholders.LogLevelPrefix;
import com.github.sjl.loggers.log.placeholders.LogLevelTextColor;
import com.github.sjl.loggers.log.placeholders.LoggerName;
import com.github.utilities.ExceptionsUtils;
import com.github.utilities.preconditions.Preconditions;

import java.time.ZonedDateTime;
import java.util.HashSet;
import java.util.Set;

public abstract class GenericLog {
    private final ZonedDateTime dateTime;
    private final LoggerLevel level;
    private final Set<Placeholder> placeholders;
    private Throwable throwable;
    private String pattern;

    public GenericLog(LoggerLevel level) {
        this.dateTime = ZonedDateTime.now();
        this.level = Preconditions.notNullArgument(level, "level");
        this.placeholders = new HashSet<>(
                Set.of(new LogDatetime(this), new LoggerName(this), new LogLevelTextColor(getLevel()), new LogLevelPrefix(getLevel()))
        );
    }

    public Set<Placeholder> getPlaceholders() {
        return Set.copyOf(placeholders);
    }

    public void newPlaceholder(Placeholder placeholder) {
        placeholders.add(Preconditions.notNullArgument(placeholder, "placeholder"));
    }

    public String getPattern() {
        return pattern;
    }

    public GenericLog setPattern(String pattern) {
        this.pattern = Preconditions.notNullWithDefault(pattern, () -> level.getLogger().getConfiguration().getLogPattern());
        return this;
    }

    public ZonedDateTime getDateTime() {
        return dateTime;
    }

    public LoggerLevel getLevel() {
        return level;
    }

    public Logger getLogger() {
        return level.getLogger();
    }

    public LoggerConfiguration getLoggerConfiguration() {
        return getLogger().getConfiguration();
    }

    public Throwable getThrowable() {
        return throwable;
    }

    public GenericLog setThrowable(Throwable throwable) {
        this.throwable = throwable;
        return this;
    }

    public GenericLog newThrowable(Throwable throwable) {
        if (this.throwable == null) {
            this.throwable = throwable;
            return this;
        }
        if (this.throwable.getCause() == null) {
            this.throwable.initCause(throwable);
            return this;
        }
        this.throwable.addSuppressed(throwable);
        return this;
    }

    public final String getMessage() {
        String message = ColorParser.parse(buildMessage());
        message = createPLsParser(message).replace();
        message = insertThrowable(message);
        return message;
    }

    protected abstract String buildMessage();

    protected String insertThrowable(String message) {
        if (throwable != null) {
            return message + "\n" + ExceptionsUtils.toString(throwable);
        }
        return message;
    }

    private PlaceholderParser createPLsParser(String message) {
        LoggerConfiguration configuration = getLoggerConfiguration();
        return new PlaceholderParser(
                configuration.getOpenPlaceholderDelimiter(),
                configuration.getClosePlaceholderDelimiter(),
                message, placeholders.toArray(new Placeholder[0])
        );
    }
}
