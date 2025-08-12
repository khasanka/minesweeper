package com.minesweeper.cli;

import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

import static org.junit.jupiter.api.Assertions.assertEquals;

class InputParserPromptIntTest {

    @Test
    void promptInt_consumes_supplier_and_accepts_valid_value() {
        String[] inputs = { "4" }; // valid between 2..26
        AtomicInteger calls = new AtomicInteger(0);
        final int[] idx = {0};
        Supplier<String> read = () -> {
            calls.incrementAndGet();
            return idx[0] < inputs.length ? inputs[idx[0]++] : null;
        };

        int v = InputParser.promptInt("enter:", 2, 26, read);
        assertEquals(4, v, "Should return the provided valid integer");
        // If this assertion runs, the method returned and did not loop.
        // calls.get() should be >= 1
    }
}
