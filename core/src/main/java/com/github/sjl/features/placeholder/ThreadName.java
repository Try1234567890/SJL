package com.github.sjl.features.placeholder;

public class ThreadName extends Placeholder {

    private ThreadName() {
        super("thread_name");
    }

    private static final class Holder {
        private static final ThreadName INSTANCE = new ThreadName();
    }

    public static ThreadName get() {
        return Holder.INSTANCE;
    }


    @Override
    public String value() {
        return Thread.currentThread().getName();
    }
}
