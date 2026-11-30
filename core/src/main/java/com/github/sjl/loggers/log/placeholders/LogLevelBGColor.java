package com.github.sjl.loggers.log.placeholders;

import com.github.sjl.features.placeholder.Placeholder;
import com.github.sjl.loggers.levels.Level;
import com.github.utilities.preconditions.Preconditions;

public class LogLevelBGColor extends Placeholder {
    private final Level level;

    public LogLevelBGColor(Level level) {
        super("level_bg_color");
        this.level = Preconditions.notNullArgument(level, "level");
    }

    @Override
    public String value() {
        return level.getColor().to24BitAnsi().getBackgroundEscapeSequence();
    }
}
