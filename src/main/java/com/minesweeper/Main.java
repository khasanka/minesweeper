package com.minesweeper;

import com.minesweeper.application.Game;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Supplier;

public final class Main {
    public static void main(String[] args) {
        Game game = new Game(new Random());
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Supplier<String> read = () -> {
            try { return br.readLine(); } catch (IOException e) { return null; }
        };
        Consumer<String> write = System.out::println;
        game.run(read, write);
    }
}