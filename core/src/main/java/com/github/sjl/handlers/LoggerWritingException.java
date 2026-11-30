package com.github.sjl.handlers;

public class LoggerWritingException extends RuntimeException {

    public LoggerWritingException() {
    }

    public LoggerWritingException(String message) {
        super(message);
    }

    public LoggerWritingException(String message, Throwable cause) {
        super(message, cause);
    }

    public LoggerWritingException(Throwable cause) {
        super(cause);
    }

    public LoggerWritingException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
