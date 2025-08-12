package com.minesweeper.cli;

import java.util.function.Supplier;

public final class InputParser {
    private InputParser() {}

    public static final class Coord {
        public final int row;
        public final int col;
        public Coord(int row, int col) { this.row = row; this.col = col; }
    }

    public static Coord parseCoordinate(String input, int size) {
        if (input == null) return null;
        String trimmed = input.trim().toUpperCase();
        if (!trimmed.matches("^[A-Z][0-9]{1,2}$")) return null;
        char rowLetter = trimmed.charAt(0);
        int row = rowLetter - 'A';
        int col = Integer.parseInt(trimmed.substring(1)) - 1;
        if (row < 0 || row >= size || col < 0 || col >= size) return null;
        return new Coord(row, col);
    }

    public static int promptInt(String prompt, int min, int max, Supplier<String> read) {
        while (true) {
            System.out.println(prompt);
            String line = read.get();
            if (line == null) return min;
            try {
                int v = Integer.parseInt(line.trim());
                if (v >= min && v <= max) return v;
            } catch (NumberFormatException ignored) {}
            System.out.println(Messages.get("int.range",min,max));
        }
    }

    // ---------- ADD THIS OVERLOAD FOR TESTS ----------
//    public static int promptIntTestSafe(String prompt, int min, int max, Supplier<String> read, int maxAttempts) {
//        int attempts = 0;
//        while (true) {
//            System.out.println(prompt);
//            String line = read.get();
//            System.out.println("[TEST DEBUG] promptInt read='" + line + "'");
//            if (line != null) {
//                try {
//                    int v = Integer.parseInt(line.trim());
//                    if (v >= min && v <= max) return v;
//                } catch (NumberFormatException ignored) {}
//            }
//            attempts++;
//            if (attempts >= maxAttempts) {
//                throw new IllegalStateException(
//                        "promptInt exceeded maxAttempts=" + maxAttempts +
//                                " (min=" + min + ", max=" + max + ", lastLine=" + line + ")"
//                );
//            }
//            System.out.println(Messages.get("int.range", min, max));
//        }
//    }
    // -----------------------------------------------

    public static Coord promptCoordinate(int size, Supplier<String> read) {
        while (true) {
            System.out.print(Messages.get("select.prompt") + "\n");
            String line = read.get();
            Coord c = parseCoordinate(line, size);
            if (c != null) return c;
            System.out.println(Messages.get("invalid.coord") + "\n");
        }
    }
}