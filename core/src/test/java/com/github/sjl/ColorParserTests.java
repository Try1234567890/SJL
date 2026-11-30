package com.github.sjl;

import com.github.sjl.features.ColorParser;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ColorParserTests {


    @Test
    @DisplayName("Test the color hex parsing")
    public void testHexParsing() {
        String stringWithColor = "<#00FFFF>This text should be aqua.";
        System.out.println(ColorParser.parse(stringWithColor));
    }
    @Test
    @DisplayName("Test the color rg parsing")
    public void testRGBParsing() {
        String stringWithColor = "<0,255,255>This text should be aqua too.";
        System.out.println(ColorParser.parse(stringWithColor));
    }
}
