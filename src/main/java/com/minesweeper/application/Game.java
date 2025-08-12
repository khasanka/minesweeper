package com.minesweeper.application;

import com.minesweeper.cli.InputParser;
import com.minesweeper.cli.Messages;
import com.minesweeper.cli.Renderer;
import com.minesweeper.model.Board;
import com.minesweeper.model.RevealOutcome;
import com.minesweeper.model.RevealResult;

import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Supplier;

public final class Game {
    private final Random rng;

    // ---------- FOR Test ----------
    private static final boolean TEST_MODE = Boolean.getBoolean("ms.test");
    // -------------------------------

    public Game(Random rng) {
        this.rng = rng;
    }

    public void run(Supplier<String> read, Consumer<String> write) {
        write.accept(Messages.get("welcome"));
        do {
            int size = askSize(read);
            int maxMines = Math.max(1, (int)Math.floor(size * size * 0.35));
            int mines = askMines(read, maxMines);
            Board board = Board.create(size, mines, rng);

            write.accept(Messages.get("minefield.header"));
            write.accept("\n" + Renderer.render(board) + "\n");

            boolean over = false;
            while (!over) {
                InputParser.Coord coord = InputParser.promptCoordinate(size, read);
                RevealOutcome outcome = board.reveal(coord.row, coord.col);
                Board next = outcome.board();
                RevealResult result = outcome.result();

                switch (result) {
                    case HIT_MINE -> {
                        write.accept(Messages.get("result.hit"));
                        write.accept("\n" + Renderer.render(next));
                        over = true;
                    }
                    case WON -> {
                        write.accept(Messages.get("result.won"));
                        write.accept("\n" + Renderer.render(next));
                        over = true;
                    }
                    case ALREADY_REVEALED -> write.accept(Messages.get("already.revealed"));
                    case CLEARED -> {
                        int count = next.cellAt(coord.row, coord.col).getAdjacentMines();
                        write.accept(Messages.get("mines.count",count));
                        write.accept(Messages.get("updated.header") + "\n" + Renderer.render(next) + "\n");
                    }
                }
                board = next;
            }
        } while (askReplay(read));
    }

//    private int askSize(Supplier<String> read) {
//        return InputParser.promptInt(Messages.get("prompt.size"),2, 26, read);
//    }
//
//    private int askMines(Supplier<String> read, int maxMines) {
//        return InputParser.promptInt(Messages.get("prompt.mines",maxMines), 1, maxMines, read);
//    }

    private int askSize(Supplier<String> read) {
//        if (TEST_MODE) {
//            return InputParser.promptIntTestSafe(Messages.get("prompt.size"), 2, 26, read, 3);
//        }
        return InputParser.promptInt(Messages.get("prompt.size"), 2, 26, read);
    }

    private int askMines(Supplier<String> read, int maxMines) {
//        if (TEST_MODE) {
//            return InputParser.promptIntTestSafe(Messages.get("prompt.mines", maxMines), 1, maxMines, read, 3);
//        }
        return InputParser.promptInt(Messages.get("prompt.mines", maxMines), 1, maxMines, read);
    }

    private boolean askReplay(Supplier<String> read) {
        System.out.println(Messages.get("replay"));
        String line = read.get();
        return line == null || !line.trim().equalsIgnoreCase("q");
    }
}