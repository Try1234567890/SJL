package com.github.sjl.configuration;

import java.util.function.Function;

public interface Configurable<T extends Configuration> {

    T getConfiguration();

    void setConfiguration(T newConfiguration);

    default void configure(Function<T, T> function) {
        T newConfiguration = function.apply(getConfiguration());
        if (newConfiguration != null)
            setConfiguration(newConfiguration);
    }

}
