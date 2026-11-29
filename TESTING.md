# Testing the Maze Game

Run every command below from the repository root (the folder containing `edu`,
`tests`, and `javadoc`). Use a JDK 17 or newer. No test framework is required.

## Automated regression checks

```sh
mkdir -p build/test-classes
javac -d build/test-classes edu/txst/project/*.java tests/edu/txst/project/*.java
java -cp build/test-classes edu.txst.project.GameEngineRegressionTest
java -cp build/test-classes edu.txst.project.LevelValidationTest
java -cp build/test-classes edu.txst.project.InvalidMovementTest
```

Each program prints PASS on success and throws an error on failure. Assertions
are explicit checks, so `-ea` is unnecessary. These checks do not open a window.

- Engine checks cover walls, boundaries, successful steps, collecting a coin
  once, all four entry directions for each directional tile, tile restoration,
  victory, board clone independence, and fresh-engine reset state.
- Level checks validate all three shipped CSV files: 6 rows, 10 columns, supported
  tiles, exactly one player and exit, and solvability. A breadth-first search
  respects directional entry restrictions and replays its route in GameEngine.
- Invalid-movement checks reject zero, diagonal, multi-cell, and extreme integer
  vectors, preserve all board cells and counters, and verify subsequent valid
  movement and coin collection. Before the movement fix, `(0,0)` increases steps
  and can leave a duplicate player tile on the following move.

## Launch and manual checks

```sh
java -cp build/test-classes edu.txst.project.MazeGUI
```

1. Choose Game > Open and select `edu/txst/project/level2.csv`.
2. Move right onto the orange right-arrow tile. Steps should become 1; the tile
   should reappear after leaving it. Try entering it while moving left from its
   right-hand neighbor: the player and step count should remain unchanged.
3. Collect a yellow coin. Check the displayed coin count increases once; leave
   and revisit the cell to confirm it cannot be collected twice.
4. Choose Game > Reset before winning. Check the original player, coins, and
   directional tiles return, with both displayed counters at zero.
5. Reopen each level and follow the routes below. Check the victory dialog and
   displayed score. After victory, movement and Reset are disabled in the current
   implementation; use Game > Open to play again.

| Level | Route | Steps | Coins | Score |
| --- | --- | ---: | ---: | ---: |
| level1.csv | DDRRURRRRRDD | 12 | 0 | -12 |
| level2.csv | RRDDRRDRRR | 10 | 1 | -5 |
| level3.csv | LLLULLUULL | 10 | 1 | -5 |

U/D/L/R mean up/down/left/right. These are shortest exit routes, not maximum-score
routes. Score is `(coins * 5) - steps`.

## Verification record and limits

Automated checks were run with OpenJDK 25. The engine and level checks also pass
against the teammate's original source; the invalid-movement checks expose the
bug before the guard and pass after it. GUI labels, rendering, menu actions, and
the victory dialog require the manual checks above and have not been manually
verified in this contribution. The level test does not change CSV loader error
handling or claim that malformed external CSV files are handled safely.
