package com.minesweeper.model;

import java.util.*;

public final class Board {
    private final int size;
    private final Cell[][] grid;
    private final int totalMines;

    private Board(int size, Cell[][] grid, int totalMines) {
        this.size = size;
        this.grid = grid;
        this.totalMines = totalMines;
    }

    public static Board create(int size, int mines, Random rng) {
        if (size < 2) throw new IllegalArgumentException("Size must be at least 2");
        int maxMines = (int)Math.floor(size * size * 0.35);
        maxMines = Math.max(1, maxMines);
        if (mines < 1 || mines > maxMines) {
            throw new IllegalArgumentException("Mines must be between 1 and " + maxMines);
        }
        Cell[][] empty = new Cell[size][size];
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                empty[r][c] = new Cell(r, c);
            }
        }
        Board b = new Board(size, empty, mines);
        return b.placeMines(rng).computeAdjacents();
    }

    public int getSize() { return size; }
    public Cell cellAt(int r, int c) { return grid[r][c]; }

    public RevealOutcome reveal(int r, int c) {
        if (r < 0 || r >= size || c < 0 || c >= size) {
            throw new IllegalArgumentException("Out of bounds");
        }
        Cell target = grid[r][c];
        if (target.isRevealed()) {
            return new RevealOutcome(this, RevealResult.ALREADY_REVEALED);
        }
        if (target.isMine()) {
            Board shown = revealAllMines();
            return new RevealOutcome(shown, RevealResult.HIT_MINE);
        }
        Cell[][] newGrid = deepCopy();
        ArrayDeque<int[]> q = new ArrayDeque<>();
        q.add(new int[]{r, c});

        while (!q.isEmpty()) {
            int[] cur = q.removeFirst();
            int cr = cur[0], cc = cur[1];
            Cell curCell = newGrid[cr][cc];
            if (!curCell.isRevealed()) newGrid[cr][cc] = curCell.reveal();
            if (newGrid[cr][cc].getAdjacentMines() == 0) {
                forEachNeighbor(cr, cc, (nr, nc) -> {
                    Cell nb = newGrid[nr][nc];
                    if (!nb.isRevealed() && !nb.isMine()) {
                        newGrid[nr][nc] = nb.reveal();
                        if (nb.getAdjacentMines() == 0) {
                            q.add(new int[]{nr, nc});
                        }
                    }
                });
            }
        }
        Board next = new Board(size, newGrid, totalMines);
        RevealResult res = next.isWon() ? RevealResult.WON : RevealResult.CLEARED;
        return new RevealOutcome(next, res);
    }

    public boolean isWon() {
        int revealed = 0;
        int mines = 0;
        for (int r = 0; r < size; r++) for (int c = 0; c < size; c++) {
            Cell cell = grid[r][c];
            if (cell.isMine()) mines++;
            else if (cell.isRevealed()) revealed++;
        }
        int totalSafe = size * size - mines;
        return revealed == totalSafe;
    }

    public List<List<Cell>> asMatrix() {
        List<List<Cell>> rows = new ArrayList<>();
        for (int r = 0; r < size; r++) {
            List<Cell> row = new ArrayList<>();
            for (int c = 0; c < size; c++) row.add(grid[r][c]);
            rows.add(row);
        }
        return rows;
    }

    // ---- internals ----

    private Board placeMines(Random rng) {
        Cell[][] newGrid = deepCopy();
        List<int[]> cells = new ArrayList<>();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                cells.add(new int[]{r, c});
            }
        }
        Collections.shuffle(cells, rng);
        int placed = 0;
        for (int[] rc : cells) {
            if (placed == totalMines) break;
            int r = rc[0], c = rc[1];
            newGrid[r][c] = newGrid[r][c].withMine();
            placed++;
        }
        return new Board(size, newGrid, totalMines);
    }

    private Board computeAdjacents() {
        Cell[][] newGrid = deepCopy();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (newGrid[r][c].isMine()) continue;
                int count = countNeighbors(r, c, (nr, nc) -> newGrid[nr][nc].isMine());
                newGrid[r][c] = newGrid[r][c].withAdjacent(count);
            }
        }
        return new Board(size, newGrid, totalMines);
    }

    private Board revealAllMines() {
        Cell[][] newGrid = deepCopy();
        for (int r = 0; r < size; r++) for (int c = 0; c < size; c++) {
            if (newGrid[r][c].isMine()) newGrid[r][c] = newGrid[r][c].reveal();
        }
        return new Board(size, newGrid, totalMines);
    }

    private interface NeighborFn { void apply(int r, int c); }
    private interface NeighborPred { boolean test(int r, int c); }

    private void forEachNeighbor(int r, int c, NeighborFn fn) {
        for (int dr = -1; dr <= 1; dr++) for (int dc = -1; dc <= 1; dc++) {
            if (dr == 0 && dc == 0) continue;
            int nr = r + dr, nc = c + dc;
            if (nr >= 0 && nr < size && nc >= 0 && nc < size) fn.apply(nr, nc);
        }
    }

    private int countNeighbors(int r, int c, NeighborPred pred) {
        int count = 0;
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) continue;
                int nr = r + dr, nc = c + dc;
                if (nr >= 0 && nr < size && nc >= 0 && nc < size) {
                    if (pred.test(nr, nc)) count++;
                }
            }
        }
        return count;
    }

    private Cell[][] deepCopy() {
        Cell[][] copy = new Cell[size][size];
        for (int r = 0; r < size; r++) for (int c = 0; c < size; c++) {
            copy[r][c] = grid[r][c];
        }
        return copy;
    }
}