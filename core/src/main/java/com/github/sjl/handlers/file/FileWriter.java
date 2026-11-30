package com.github.sjl.handlers.file;

import com.github.sjl.handlers.LoggerWriter;
import com.github.sjl.handlers.LoggerWritingException;
import com.github.sjl.loggers.log.GenericLog;
import com.github.utilities.preconditions.Preconditions;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class FileWriter implements LoggerWriter {
    private final Path path;

    public FileWriter(Path path) {
        try {
            this.path = Preconditions.notNullArgument(path, "path");
            if (Files.exists(path)) {
                throw new IllegalArgumentException("File already exists: " + path);
            }
            if (Files.isDirectory(path)) {
                throw new IllegalArgumentException("Path is a directory, not a file: " + path);
            }
            Files.createDirectories(path.getParent());
            Files.createFile(path);
        } catch (IOException e) {
            throw new IllegalArgumentException("Unable to create the file at " + path, e);
        }
    }

    public FileWriter(File file) {
        this(file.toPath());
    }

    @Override
    public void wrote(GenericLog log) throws LoggerWritingException {
        try {
            Files.writeString(path, log.getMessage(), StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new LoggerWritingException("Failed to write to file: " + path, e);
        }
    }
}
