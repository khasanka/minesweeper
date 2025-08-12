package com.minesweeper.model;

import org.junit.jupiter.api.Test;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class BoardTest {
    @Test
    void create_rejects_invalid_size_or_mines() {
        assertThrows(IllegalArgumentException.class, () -> Board.create(1, 1, new Random(1)));
        assertThrows(IllegalArgumentException.class, () -> Board.create(4, 0, new Random(1)));
        int max = (int)Math.floor(4*4*0.35);
        assertThrows(IllegalArgumentException.class, () -> Board.create(4, max+1, new Random(1)));
    }

    @Test
    void create_places_exact_number_of_mines_on_seeded_rng() {
        Random rng = new Random(42);
        Board board = Board.create(4, 3, rng);
        long mines = board.asMatrix().stream().flatMap(java.util.Collection::stream).filter(Cell::isMine).count();
        assertEquals(3, mines);
    }

    @Test
    void adjacent_counts_are_correct() {
        Random rng = new Random(42);
        Board board = Board.create(4, 3, rng);
        Cell c00 = board.cellAt(0,0);
        if (!c00.isMine()) {
            int expected = 0;
            for (int r=0; r<=1; r++) for (int c=0; c<=1; c++) {
                if (!(r==0 && c==0) && board.cellAt(r,c).isMine()) expected++;
            }
            assertEquals(expected, c00.getAdjacentMines());
        }
    }

    @Test
    void reveal_empty_cell_performs_flood_fill() {
        Random rng = new Random(123);
        Board board = Board.create(4, 2, rng);
        int rr=-1, cc=-1;
        outer:
        for (int r=0; r<4; r++) {
            for (int c=0; c<4; c++) {
                Cell cell = board.cellAt(r,c);
                if (!cell.isMine() && cell.getAdjacentMines()==0) {
                    rr=r;
                    cc=c;
                    break outer;
                }
            }
        }
        assertTrue(rr>=0, "Expected at least one zero cell");
        RevealOutcome out = board.reveal(rr, cc);
        assertTrue(out.result()==RevealResult.CLEARED || out.result()==RevealResult.WON);

        Board next = out.board();
        long revealedZeros = next.asMatrix().stream().flatMap(java.util.Collection::stream)
                .filter(c -> c.isRevealed() && !c.isMine() && c.getAdjacentMines()==0).count();
        assertTrue(revealedZeros >= 1);
    }

    @Test
    void reveal_returns_hit_mine_when_revealing_a_mine() {
        Random rng = new Random(7);
        Board board = Board.create(3, 1, rng);
        int mr=-1, mc=-1;
        outer: for (int r=0;r<3;r++) {
            for (int c=0;c<3;c++) {
                if (board.cellAt(r,c).isMine()) {
                    mr=r;
                    mc=c;
                    break outer;
                }
            }
        }
        RevealOutcome outcome = board.reveal(mr, mc);
        assertEquals(RevealResult.HIT_MINE, outcome.result());
    }

    @Test
    void reveal_returns_already_revealed_when_clicking_revealed_cell() {
        Random rng = new Random(11);
        Board board = Board.create(3, 1, rng);
        int sr=-1, sc=-1;
        outer: for (int r=0;r<3;r++) {
            for (int c=0;c<3;c++) {
                if (!board.cellAt(r,c).isMine()) {
                    sr=r;
                    sc=c;
                    break outer;
                }
            }
        }
        RevealOutcome first = board.reveal(sr, sc);
        RevealOutcome second = first.board().reveal(sr, sc);
        assertEquals(RevealResult.ALREADY_REVEALED, second.result());
    }

    @Test
    void isWon_true_when_all_safe_cells_revealed() {
        Random rng = new Random(9);
        Board board = Board.create(3, 1, rng);
        for (int r=0; r<3; r++) for (int c=0; c<3; c++) {
            if (!board.cellAt(r,c).isMine()) {
                board = board.reveal(r,c).board();
            }
        }
        assertTrue(board.isWon());
    }

    @Test
    void reveal_throws_on_out_of_bounds() {
        Random rng = new Random(1);
        Board board = Board.create(3, 1, rng);
        assertThrows(IllegalArgumentException.class, () -> board.reveal(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> board.reveal(3, 0));
        assertThrows(IllegalArgumentException.class, () -> board.reveal(0, 3));
    }

}