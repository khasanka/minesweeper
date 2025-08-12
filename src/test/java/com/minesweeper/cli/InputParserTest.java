package com.minesweeper.cli;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InputParserTest {

    @Test
    void parse_valid_coordinate() {
        var c = InputParser.parseCoordinate("B3", 5);
        assertNotNull(c);
        assertEquals(1, c.row);
        assertEquals(2, c.col);
    }

    @Test
    void reject_out_of_bounds() {
        assertNull(InputParser.parseCoordinate("Z99", 5));
    }

    @Test
    void reject_malformed() {
        assertNull(InputParser.parseCoordinate("33A", 5));
        assertNull(InputParser.parseCoordinate("AA", 5));
        assertNull(InputParser.parseCoordinate("", 5));
    }

}