# Minesweeper (Java, CLI)

A clean, test-driven Minesweeper implementation for the command line in **Java 17**.

## Features
- Square grid with user-specified size and number of mines (<= 35% cap).
- Random mine placement.
- Reveal logic with BFS flood fill when a cell has zero adjacent mines.
- Win when all non-mine cells are revealed; lose if a mine is revealed.
- CLI with coordinates like `A1`, `B3`, etc.
- SOLID design, small classes, unit and end-to-end tests.

## Requirements
- **JDK 17+**
- **Gradle 8+**

> Wrapper files are not included. You can generate one with `gradle wrapper` if needed.

## Run
```bash
gradle run
```

## Test
```bash
gradle test
```

## Structure
```
src/
  main/java/com/minesweeper/
    Cell.java
    Board.java
    RevealResult.java
    RevealOutcome.java
    Renderer.java
    InputParser.java
    Game.java
    Main.java
  test/java/com/minesweeper/
    BoardTest.java
    InputParserTest.java
    GameE2ETest.java
```