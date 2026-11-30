package com.github.sjl.loggers;

import com.github.sjl.loggers.levels.Level;
import com.github.sjl.loggers.log.GenericLog;

import java.util.Collection;

/**
 * Defines the logging operations available to callers.
 *
 * <p>Supports preconstructed log objects, explicit logging levels and
 * convenience methods for common severity levels. Messages may be supplied
 * individually, as variable-length arguments or as collections, optionally
 * accompanied by a throwable.
 */
public interface Logs {

    /**
     * Logs the given log object using all registered handlers.
     *
     * @param log the log object to log
     */
    void log(GenericLog log);

    /**
     * Logs the string representation of the given non-null object at the given logging level using all registered handlers.
     * The string representation is obtained using {@link Object#toString()}.
     *
     * @param level the logging level
     * @param value the object to log
     */
    void log(Level level, Object value);

    /**
     * Logs the given non-null throwable at the given logging level using all registered handlers.
     *
     * @param level the logging level
     * @param value the throwable to log
     */
    void log(Level level, Throwable value);

    /**
     * Logs the given message at the given logging level.
     *
     * @param level the logging level
     * @param message the message to log
     */
    void log(Level level, String message);

    /**
     * Logs the given messages at the given logging level.
     *
     * @param level the logging level
     * @param messages the messages to log
     */
    void log(Level level, String... messages);

    /**
     * Logs the given messages at the given logging level.
     *
     * @param level the logging level
     * @param messages the messages to log
     */
    void log(Level level, Collection<String> messages);

    /**
     * Logs the given message at the given logging level together with the supplied throwable.
     *
     * @param level the logging level
     * @param t the throwable associated with the log message or messages
     * @param message the message to log
     */
    void log(Level level, Throwable t, String message);

    /**
     * Logs the given messages at the given logging level together with the supplied throwable.
     *
     * @param level the logging level
     * @param t the throwable associated with the log message or messages
     * @param messages the messages to log
     */
    void log(Level level, Throwable t, String... messages);

    /**
     * Logs the given messages at the given logging level together with the supplied throwable.
     *
     * @param level the logging level
     * @param t the throwable associated with the log message or messages
     * @param messages the messages to log
     */
    void log(Level level, Throwable t, Collection<String> messages);

    /**
     * Logs the string representation of the given object at the INFO level.
     * The string representation is obtained using {@link Object#toString()}.
     *
     * @param value the object to log
     */
    void info(Object value);

    /**
     * Logs the given throwable at the INFO level.
     *
     * @param value the throwable to log
     */
    void info(Throwable value);

    /**
     * Logs the given message at the INFO level.
     *
     * @param message the message to log
     */
    void info(String message);

    /**
     * Logs the given messages at the INFO level.
     *
     * @param messages the messages to log
     */
    void info(String... messages);

    /**
     * Logs the given messages at the INFO level.
     *
     * @param messages the messages to log
     */
    void info(Collection<String> messages);

    /**
     * Logs the given message at the INFO level together with the supplied throwable.
     *
     * @param t the throwable associated with the log message or messages
     * @param message the message to log
     */
    void info(Throwable t, String message);

    /**
     * Logs the given messages at the INFO level together with the supplied throwable.
     *
     * @param t the throwable associated with the log message or messages
     * @param messages the messages to log
     */
    void info(Throwable t, String... messages);

    /**
     * Logs the given messages at the INFO level together with the supplied throwable.
     *
     * @param t the throwable associated with the log message or messages
     * @param messages the messages to log
     */
    void info(Throwable t, Collection<String> messages);

    /**
     * Logs the string representation of the given object at the WARN level.
     * The string representation is obtained using {@link Object#toString()}.
     *
     * @param value the object to log
     */
    void warn(Object value);

    /**
     * Logs the given throwable at the WARN level.
     *
     * @param value the throwable to log
     */
    void warn(Throwable value);

    /**
     * Logs the given message at the WARN level.
     *
     * @param message the message to log
     */
    void warn(String message);

    /**
     * Logs the given messages at the WARN level.
     *
     * @param messages the messages to log
     */
    void warn(String... messages);

    /**
     * Logs the given messages at the WARN level.
     *
     * @param messages the messages to log
     */
    void warn(Collection<String> messages);

    /**
     * Logs the given message at the WARN level together with the supplied throwable.
     *
     * @param t the throwable associated with the log message or messages
     * @param message the message to log
     */
    void warn(Throwable t, String message);

    /**
     * Logs the given messages at the WARN level together with the supplied throwable.
     *
     * @param t the throwable associated with the log message or messages
     * @param messages the messages to log
     */
    void warn(Throwable t, String... messages);

    /**
     * Logs the given messages at the WARN level together with the supplied throwable.
     *
     * @param t the throwable associated with the log message or messages
     * @param messages the messages to log
     */
    void warn(Throwable t, Collection<String> messages);

    /**
     * Logs the string representation of the given object at the ERROR level.
     * The string representation is obtained using {@link Object#toString()}.
     *
     * @param value the object to log
     */
    void error(Object value);

    /**
     * Logs the given throwable at the ERROR level.
     *
     * @param value the throwable to log
     */
    void error(Throwable value);

    /**
     * Logs the given message at the ERROR level.
     *
     * @param message the message to log
     */
    void error(String message);

    /**
     * Logs the given messages at the ERROR level.
     *
     * @param messages the messages to log
     */
    void error(String... messages);

    /**
     * Logs the given messages at the ERROR level.
     *
     * @param messages the messages to log
     */
    void error(Collection<String> messages);

    /**
     * Logs the given message at the ERROR level together with the supplied throwable.
     *
     * @param t the throwable associated with the log message or messages
     * @param message the message to log
     */
    void error(Throwable t, String message);

    /**
     * Logs the given messages at the ERROR level together with the supplied throwable.
     *
     * @param t the throwable associated with the log message or messages
     * @param messages the messages to log
     */
    void error(Throwable t, String... messages);

    /**
     * Logs the given messages at the ERROR level together with the supplied throwable.
     *
     * @param t the throwable associated with the log message or messages
     * @param messages the messages to log
     */
    void error(Throwable t, Collection<String> messages);

    /**
     * Logs the string representation of the given object at the FATAL level.
     * The string representation is obtained using {@link Object#toString()}.
     *
     * @param value the object to log
     */
    void fatal(Object value);

    /**
     * Logs the given throwable at the FATAL level.
     *
     * @param value the throwable to log
     */
    void fatal(Throwable value);

    /**
     * Logs the given message at the FATAL level.
     *
     * @param message the message to log
     */
    void fatal(String message);

    /**
     * Logs the given messages at the FATAL level.
     *
     * @param messages the messages to log
     */
    void fatal(String... messages);

    /**
     * Logs the given messages at the FATAL level.
     *
     * @param messages the messages to log
     */
    void fatal(Collection<String> messages);

    /**
     * Logs the given message at the FATAL level together with the supplied throwable.
     *
     * @param t the throwable associated with the log message or messages
     * @param message the message to log
     */
    void fatal(Throwable t, String message);

    /**
     * Logs the given messages at the FATAL level together with the supplied throwable.
     *
     * @param t the throwable associated with the log message or messages
     * @param messages the messages to log
     */
    void fatal(Throwable t, String... messages);

    /**
     * Logs the given messages at the FATAL level together with the supplied throwable.
     *
     * @param t the throwable associated with the log message or messages
     * @param messages the messages to log
     */
    void fatal(Throwable t, Collection<String> messages);

    /**
     * Logs the string representation of the given object at the DEBUG level.
     * The string representation is obtained using {@link Object#toString()}.
     *
     * @param value the object to log
     */
    void debug(Object value);

    /**
     * Logs the given throwable at the DEBUG level.
     *
     * @param value the throwable to log
     */
    void debug(Throwable value);

    /**
     * Logs the given message at the DEBUG level.
     *
     * @param message the message to log
     */
    void debug(String message);

    /**
     * Logs the given messages at the DEBUG level.
     *
     * @param messages the messages to log
     */
    void debug(String... messages);

    /**
     * Logs the given messages at the DEBUG level.
     *
     * @param messages the messages to log
     */
    void debug(Collection<String> messages);

    /**
     * Logs the given message at the DEBUG level together with the supplied throwable.
     *
     * @param t the throwable associated with the log message or messages
     * @param message the message to log
     */
    void debug(Throwable t, String message);

    /**
     * Logs the given messages at the DEBUG level together with the supplied throwable.
     *
     * @param t the throwable associated with the log message or messages
     * @param messages the messages to log
     */
    void debug(Throwable t, String... messages);

    /**
     * Logs the given messages at the DEBUG level together with the supplied throwable.
     *
     * @param t the throwable associated with the log message or messages
     * @param messages the messages to log
     */
    void debug(Throwable t, Collection<String> messages);


}
