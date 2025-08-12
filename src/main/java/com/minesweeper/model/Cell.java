package com.minesweeper.model;

public final class Cell {
    private final int row;
    private final int col;
    private final boolean mine;
    private final int adjacentMines;
    private final boolean revealed;

    public Cell(int row, int col) {
        this(row, col, false, 0, false);
    }

    public Cell(int row, int col, boolean mine, int adjacentMines, boolean revealed) {
        this.row = row;
        this.col = col;
        this.mine = mine;
        this.adjacentMines = adjacentMines;
        this.revealed = revealed;
    }

    public int getRow() {
        return row;
    }
    public int getCol() {
        return col;
    }
    public boolean isMine() {
        return mine;
    }
    public int getAdjacentMines() {
        return adjacentMines;
    }
    public boolean isRevealed() {
        return revealed;
    }

    public Cell reveal() {
        return new Cell(row, col, mine, adjacentMines, true);
    }
    public Cell withMine() {
        return new Cell(row, col, true, adjacentMines, revealed);
    }
    public Cell withAdjacent(int count) {
        return new Cell(row, col, mine, count, revealed);
    }
}