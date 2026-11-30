package com.github.sjl;

import com.github.sjl.features.placeholder.PlaceholderParser;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PlaceholdersParserTests {

    @Test
    @DisplayName("Test the placeholders parsing")
    public void testHexParsing() {
        String stringWithPlaceholder = new PlaceholderParser(
                "{{", "}}", "This text is wrote in {{thread_name}}."
        ).replace();

        System.out.println(stringWithPlaceholder);
    }

    @Test
    @DisplayName("Test the placeholders parsing with unclosed placeholders")
    public void testHexParsingWithUnclosed() {
        String stringWithPlaceholder = new PlaceholderParser(
                "{{", "}}", "This text is wrote in {{thread_name}} {{thread_name}."
        ).replace();

        System.out.println(stringWithPlaceholder);
    }

}
