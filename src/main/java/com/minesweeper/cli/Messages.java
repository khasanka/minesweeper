package com.minesweeper.cli;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.ResourceBundle;

public final class Messages {
    private static final ResourceBundle BUNDLE =
            ResourceBundle.getBundle("com.minesweeper.cli.Messages", Locale.getDefault());

    public static String get(String key, Object... args) {
        return MessageFormat.format(BUNDLE.getString(key), args);
    }
}
