package com.github.sjl.features;

import com.github.utilities.preconditions.Preconditions;

import java.util.regex.MatchResult;
import java.util.regex.Pattern;

public class ColorParser {

    private static final Pattern TAG = Pattern.compile("<#([0-9a-fA-F]{6})>|<\\h*(\\d{1,3})\\h*,\\h*(\\d{1,3})\\h*,\\h*(\\d{1,3})\\h*>|\\[(\\d{1,3}(?:;\\d{1,3})*)m?]");

    public static String parse(String text) {
        return TAG.matcher(Preconditions.notNullArgument(text, "text"))
                .replaceAll(match -> replacement(match, false));
    }

    public static String strip(String text) {
        return TAG.matcher(Preconditions.notNullArgument(text, "text"))
                .replaceAll(match -> replacement(match, true));
    }

    private static String replacement(MatchResult match, boolean strip) {
        String hex = match.group(1);
        if (hex != null) {
            int rgb = Integer.parseInt(hex, 16);
            return strip ? "" : ansiRgb(rgb >> 16, (rgb >> 8) & 255, rgb & 255);
        }

        String ansi = match.group(5);
        if (ansi != null) {
            return strip ? "" : "\u001B[" + ansi + "m";
        }

        int red = Integer.parseInt(match.group(2));
        int green = Integer.parseInt(match.group(3));
        int blue = Integer.parseInt(match.group(4));
        if (red > 255 || green > 255 || blue > 255) {
            return match.group();
        }
        return strip ? "" : ansiRgb(red, green, blue);
    }

    private static String ansiRgb(int red, int green, int blue) {
        return "\u001B[38;2;" + red + ";" + green + ";" + blue + "m";
    }
}
