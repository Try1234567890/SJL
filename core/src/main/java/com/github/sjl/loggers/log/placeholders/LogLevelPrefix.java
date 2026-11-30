package com.github.sjl.loggers.log.placeholders;

import com.github.sjl.features.placeholder.Placeholder;
import com.github.sjl.loggers.levels.Level;
import com.github.utilities.preconditions.Preconditions;

public class LogLevelPrefix extends Placeholder {
    private final Level level;

    public LogLevelPrefix(Level level) {
        super("level_prefix");
        this.level = Preconditions.notNullArgument(level, "level");
    }

    @Override
    public String value() {
        return level.getPrefix();
    }
}
