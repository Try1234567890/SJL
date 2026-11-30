package com.github.sjl.handlers.stream;

import com.github.sjl.configuration.Configurable;
import com.github.sjl.configuration.Configuration;
import com.github.sjl.handlers.LoggerWriter;
import com.github.sjl.handlers.LoggerWritingException;
import com.github.sjl.loggers.log.GenericLog;
import com.github.utilities.options.BooleanOption;

import java.io.OutputStream;

public class StreamWriter implements LoggerWriter, Configurable<StreamWriter.StreamWriterConfiguration> {
    private final OutputStream stream;
    private StreamWriterConfiguration configuration;

    public StreamWriter(OutputStream stream) {
        this.stream = stream;
        this.configuration = new StreamWriterConfiguration();
    }

    public OutputStream getStream() {
        return stream;
    }

    @Override
    public StreamWriterConfiguration getConfiguration() {
        return configuration;
    }

    @Override
    public void setConfiguration(StreamWriterConfiguration newConfiguration) {
        this.configuration = newConfiguration;
    }

    @Override
    public void wrote(GenericLog log) throws LoggerWritingException {
        try {
            stream.write(log.getMessage().getBytes());
        } catch (Exception e) {
            throw new LoggerWritingException("Failed to write to stream", e);
        }
        if (configuration.isFlushEveryWrite()) flush();
    }

    public void flush() throws LoggerWritingException {
        try {
            stream.flush();
        } catch (Exception e) {
            throw new LoggerWritingException("Failed to flush stream", e);
        }
    }

    public static class StreamWriterConfiguration implements Configuration {
        private final BooleanOption FLUSH_EVERY_WRITE = new BooleanOption(true);

        public boolean isFlushEveryWrite() {
            return FLUSH_EVERY_WRITE.get();
        }

        public StreamWriterConfiguration withFlushEveryWrite(boolean flushEveryWrite) {
            FLUSH_EVERY_WRITE.set(flushEveryWrite);
            return this;
        }

        public StreamWriterConfiguration flushEveryWrite() {
            FLUSH_EVERY_WRITE.set(true);
            return this;
        }

        public StreamWriterConfiguration notFlushEveryWrite() {
            FLUSH_EVERY_WRITE.set(false);
            return this;
        }

        @Override
        public Configuration getDefault() {
            return new StreamWriterConfiguration();
        }
    }

}
