package com.github.sjl.features.placeholder;

import com.github.sjl.features.IndexedText;
import com.github.sjl.features.Range;
import com.github.utilities.preconditions.Preconditions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PlaceholderParser implements GenericPlaceholderParser {

    private final String openDelimiter;
    private final String closeDelimiter;
    private final String text;
    private final List<IndexedText> occurrences;
    private final Map<String, Placeholder> localPlaceholders;

    public PlaceholderParser(String openDelimiter, String closeDelimiter, String text) {
        this(openDelimiter, closeDelimiter, text, new Placeholder[0]);
    }

    public PlaceholderParser(String openDelimiter, String closeDelimiter, String text,
                             Placeholder... placeholders) {
        this.openDelimiter = requireDelimiter(openDelimiter);
        this.closeDelimiter = requireDelimiter(closeDelimiter);
        this.text = Preconditions.notNullArgument(text, "text");

        Map<String, Placeholder> byName = new HashMap<>();
        for (Placeholder placeholder : placeholders) {
            if (byName.putIfAbsent(placeholder.name(), placeholder) != null) {
                throw new IllegalArgumentException("Duplicate local placeholder: " + placeholder.name());
            }
        }

        this.localPlaceholders = Map.copyOf(byName);
        this.occurrences = scan();
    }

    @Override
    public String openDelimiter() {
        return openDelimiter;
    }

    @Override
    public String closeDelimiter() {
        return closeDelimiter;
    }

    @Override
    public int count() {
        return occurrences.size();
    }

    @Override
    public IndexedText[] retrieve() {
        return occurrences.toArray(IndexedText[]::new);
    }

    @Override
    public IndexedText retrieve(int index) {
        return occurrences.get(index);
    }

    @Override
    public Placeholder[] resolve() {
        Placeholder[] resolved = new Placeholder[count()];
        for (int index = 0; index < resolved.length; index++) {
            resolved[index] = resolve(index);
        }
        return resolved;
    }

    @Override
    public Placeholder resolve(int index) {
        return resolveName(retrieve(index).text());
    }

    public String replace() {
        StringBuilder result = new StringBuilder(text.length());
        int cursor = 0;
        for (IndexedText occurrence : occurrences) {
            Placeholder placeholder = resolveName(occurrence.text());
            if (placeholder != null) {
                Range range = occurrence.range();
                result.append(text, cursor, range.start());
                result.append(placeholder.value());
                cursor = range.end();
            }
        }
        return result.append(text, cursor, text.length()).toString();
    }

    private Placeholder resolveName(String name) {
        Placeholder local = localPlaceholders.get(name);
        return local != null ? local : Placeholders.getInstance().retrieveValue(name);
    }

    private List<IndexedText> scan() {
        List<IndexedText> matches = new ArrayList<>();
        int start = text.indexOf(openDelimiter);
        while (start >= 0) {
            int nameStart = start + openDelimiter.length();
            int close = text.indexOf(closeDelimiter, nameStart);
            if (close < 0) {
                break;
            }

            int nested = text.indexOf(openDelimiter, nameStart);
            if (nested >= 0 && nested < close) {
                start = nested;
                continue;
            }

            int end = close + closeDelimiter.length();
            if (close > nameStart) {
                matches.add(new IndexedText(text.substring(nameStart, close), new Range(start, end)));
            }
            start = text.indexOf(openDelimiter, end);
        }
        return matches;
    }

    private static String requireDelimiter(String delimiter) {
        if (Preconditions.notNullArgument(delimiter, "delimiter").isEmpty()) {
            throw new IllegalArgumentException("A delimiter cannot be empty");
        }
        return delimiter;
    }
}
