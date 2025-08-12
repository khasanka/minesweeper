package com.minesweeper.application;

import com.minesweeper.cli.Messages;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.Random;
import java.util.function.Supplier;
import java.util.function.Consumer;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    @Test
    void game_e2e_via_supplier_does_not_block() {
        // Enable the TEST_MODE in Game (uses promptIntTestSafe)
//        System.setProperty("ms.test", "true");

        Game game = new Game(new Random(1));

        String[] inputs = new String[] {
                "4",  // size
                "2",  // mines
                "A1", // move 1
                "B2", // move 2
                "q"   // quit at replay
        };

        final int[] idx = {0};
        Supplier<String> read = () -> {
            String v = (idx[0] < inputs.length) ? inputs[idx[0]++] : "q";
            System.out.println("[TEST SUPPLIER] -> '" + v + "'");
            return v;
        };

        StringBuilder buf = new StringBuilder();
        Consumer<String> write = s -> buf.append(s).append('\n');

        assertTimeoutPreemptively(Duration.ofSeconds(5), () -> game.run(read, write));

        String out = buf.toString();
        assertTrue(out.contains(Messages.get("result.hit")));
    }
}
