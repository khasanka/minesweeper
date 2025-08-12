# Design Documentation - Minesweeper (Java CLI)

---

##  Goals
- Clean separation of concerns between **game logic**, **application orchestration**, and **UI**.
- Fully testable game loop (no blocking System.in in tests).
- Maintainable, extendable architecture.
- Production-ready coding style with SOLID principles.

---

## Architecture

### 1. **Domain Layer (model)**
- **`Cell`** - Immutable representation of a cell on the board:
  - Whether it contains a mine.
  - Number of adjacent mines.
  - Reveal state.
- **`Board`** - Immutable game board:
  - Creates new boards (`create()`).
  - Handles cell revealing (`reveal()`).
  - Determines win/loss state.
  - Provides 2D view (`asMatrix()`).
- **`RevealResult`** - Enum for outcomes: `CLEARED`, `HIT_MINE`, `ALREADY_REVEALED`, `WON`.
- **`RevealOutcome`** - Wraps a `RevealResult` and a **new** board instance (immutability).

### 2. **Application Layer**
- **`Game`** - Orchestrates game flow:
  - Requests input for size/mines.
  - Handles game loop and replay.
  - Uses injected I/O (`Supplier<String>`, `Consumer<String>`) for testability.

### 3. **UI Adapter Layer (cli)**
- **`InputParser`** - Validates and parses player input.
- **`Renderer`** - ASCII rendering of the board.
- **`Messages`** - Loads text from `Messages.properties` (i18n support).

---

##  Directory Structure
```
src/
  main/java/com/minesweeper/
    model/
      Board.java
      Cell.java
      RevealOutcome.java
      RevealResult.java
    application/
      Game.java
    cli/
      InputParser.java
      Renderer.java
      Messages.java
  main/resources/com/minesweeper/cli/
      Messages.properties
  test/java/com/minesweeper/
      model/BoardTest.java
      cli/InputParserTest.java
      cli/InputParserPromptIntTest.java
      application/GameTest.java
```

---

##  Testing Strategy
- **`BoardTest`** - Mine placement, adjacency calculation, flood-fill, win/loss detection.
- **`InputParserTest`** - Valid and invalid coordinate parsing.
- **`GameTest`** - End-to-end gameplay in deterministic test mode (predefined moves).

---

##  Assumptions
- Board is always **square**.
- Valid sizes: 2-26.
- Mine count limit: ≤ 35% of total cells.
- Invalid inputs prompt re-entry (limited attempts in tests).
- Replay logic is included.

---

##  Key Algorithms
### Flood Fill Reveal
- When a zero-adjacent cell is revealed, recursively reveal all connected zero-adjacent cells and their border cells.
- Implemented using BFS for efficiency.

### Mine Placement
- All coordinates shuffled with `Random`, first *K* selected as mine positions.
- Seeded `Random` in tests for reproducibility.

---

##  Extension Points
- **Flagging Mines:** Add `flagged` field to `Cell`.
- **Themes:** Use ANSI colors for rendering.
- **Persistence:** Add save/load functionality.

---

##  Environment
- JDK 17+
- Gradle Wrapper included (`./gradlew`)
- Works on Windows, Linux, macOS

---

##  How to Run
```bash
./gradlew run
```
*(Windows PowerShell: `gradlew.bat run`)*

---

##  How to Test
```bash
./gradlew test
```
Reports: `build/reports/tests/test/index.html`

---
