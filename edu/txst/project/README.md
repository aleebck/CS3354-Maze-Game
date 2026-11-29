# Java Maze Game

A grid-based maze game developed using Java and Swing for the CS3354 Object-Oriented Programming course at Texas State University.

## Features

- Interactive maze navigation using arrow keys
- Coin collection and score calculation
- Real-time step and coin counters
- One-way directional tiles
- Three playable maze levels
- CSV-based level loading
- Game reset functionality
- Generated Javadoc documentation

## Custom Feature: One-Way Directional Tiles

Orange directional tiles restrict the direction in which a player can enter them.

| Tile | Direction |
|---|---|
| 7 | Right → |
| 8 | Left ← |
| 9 | Up ↑ |
| 10 | Down ↓ |

Invalid movements are blocked without increasing the step counter.

## Technologies

- Java
- Java Swing
- Object-Oriented Programming
- CSV File Handling
- Javadoc

## Getting Started

Run these commands from the repository root (the folder containing `edu`).
Use a JDK 17 or newer.

### Compile

```bash
javac edu/txst/project/*.java
```

### Run

```bash
java edu.txst.project.MazeGUI
```

Select **Game > Open** and choose a CSV level from `edu/txst/project/`.

## Scoring

```
Score = (Coins * 5) - Steps
```

The objective is to reach the exit while collecting coins and minimizing unnecessary movements.

## Testing

See [TESTING.md](../../../TESTING.md) for automated regression checks, manual
checks, and verified winning routes.

## Documentation

Generated API documentation is available in the `javadoc` directory.

## Acknowledgments

Based on the original CS3354 maze project provided by the course instructor, with bug fixes, additional levels, and custom directional tile functionality.