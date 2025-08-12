# Minesweeper (Java CLI)

A clean, test-driven **Minesweeper** game implemented in **Java 17** with Gradle, following SOLID principles and clean code practices.

---

##  Overview
This project simulates the classic Minesweeper game in a **command-line interface**.  
It is fully playable by the user, tested with automated unit/E2E tests, and is designed to be **maintainable, extendable, and platform-independent**.

---

##  Environment Requirements
- **Java Development Kit (JDK) 17** or higher
- **Gradle Wrapper** (included in project - no global Gradle install needed)
- Operating Systems:
    - Windows
    - Linux
    - macOS

---

##  How to Build & Run

### 1️ Clone the Repository
```bash
git clone <repository-url>
cd minesweeper-java
```

### 2️ Build the Project
```bash
./gradlew build
```
*(On Windows PowerShell, use `gradlew.bat build`)*

### 3️ Run the Game
```bash
./gradlew run
```

---

##  Running Tests
```bash
./gradlew test
```
You will see test results in the terminal and HTML reports under:
```
build/reports/tests/test/index.html
```

---

##  Gameplay Instructions
1. **Start:** Enter grid size (**2-26**).
2. **Mines:** Enter number of mines (max ≈ 35% of total squares).
3. **Play:** Enter coordinates (e.g., `A1`, `B2`) to uncover cells.
    - If the selected cell has **0 adjacent mines**, the game automatically reveals connected safe cells.
    - If the selected cell has a **mine**, game over.
4. **Winning:** Reveal all safe cells to win.
5. **Replay:** After game ends, press **Enter** to play again or `q` to quit.

---

##  Project Structure
```
src/
  main/java/com/minesweeper/
    model/           # Game domain logic (no I/O)
    application/     # Game orchestration
    cli/             # Command-line UI adapter
  main/resources/    # CLI messages (i18n-ready)
  test/java/com/minesweeper/
    model/           # Unit tests for domain
    cli/             # Tests for CLI parsing
    application/     # E2E game flow tests
```

---

##  Assumptions
- Grid is always **square** (N×N).
- Grid size range: **2-26** (rows labeled A-Z).
- Max mines: **floor(0.35 × total cells)**, at least 1.
- User inputs are **case-insensitive**; spaces are trimmed.
- Invalid inputs trigger a retry prompt (max attempts for tests).

---

##  Features
- Flood-fill reveal for zero-adjacent cells.
- Replay without restarting the program.
- Deterministic test mode for reproducible results.
- Internationalization-ready via `Messages.properties`.

---

##  Future Improvements
- Flag/unflag cells (mark suspected mines).
- Color-coded terminal output.
- GUI or web frontend.
- Save/load game state.

---

