package com.minesweeper.cli;

import com.minesweeper.model.Board;
import com.minesweeper.model.Cell;

public final class Renderer {
    private Renderer() {}

    public static String render(Board board) {
        int size = board.getSize();
        StringBuilder header = new StringBuilder();
        header.append("  ");
        for (int c = 1; c <= size; c++) {
            header.append(c);
            if (c < size) header.append(" ");
        }
        StringBuilder rows = new StringBuilder();
        for (int r = 0; r < size; r++) {
            rows.append((char)('A' + r)).append(" ");
            for (int c = 0; c < size; c++) {
                Cell cell = board.cellAt(r, c);
                String token;
                if (cell.isRevealed() && cell.isMine()) {
                    token = "*";
                } else if (cell.isRevealed()) {
                    token = Integer.toString(cell.getAdjacentMines());
                } else token = "_";
                rows.append(token);
                if (c < size - 1) rows.append(" ");
            }
            if (r < size - 1) rows.append("\n");
        }
        return header.toString() + "\n" + rows.toString();
    }
}