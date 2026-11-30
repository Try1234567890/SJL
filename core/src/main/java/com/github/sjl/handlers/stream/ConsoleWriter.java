package com.github.sjl.handlers.stream;

public class ConsoleWriter extends StreamWriter {

    private ConsoleWriter() {
        super(System.out);
        getConfiguration().notFlushEveryWrite();
    }

    private static final class Holder {
        private static final ConsoleWriter INSTANCE = new ConsoleWriter();
    }

    public static ConsoleWriter get() {
        return Holder.INSTANCE;
    }
}
