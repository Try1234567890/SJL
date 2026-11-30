package com.github.sjl.handlers;

import com.github.sjl.loggers.log.GenericLog;

public interface LoggerWriter {

    void wrote(GenericLog log) throws LoggerWritingException;

}
