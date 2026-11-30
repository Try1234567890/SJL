package com.github.sjl.features.placeholder;

import com.github.sjl.features.IndexedText;

public interface GenericPlaceholderParser {

    String openDelimiter();

    String closeDelimiter();

    int count();

    IndexedText[] retrieve();

    IndexedText retrieve(int index);

    Placeholder[] resolve();

    Placeholder resolve(int index);

}
