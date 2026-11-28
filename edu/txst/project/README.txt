16-Bit Maze Game

Custom Feature: One-Way Directional Tiles

The game introduces orange directional tiles that restrict the direction in which the player can enter them.

Tile Types:
- 7: Right only
- 8: Left only
- 9: Up only
- 10: Down only

Attempting to enter a directional tile from an incorrect direction blocks movement without increasing the step counter. Directional tiles remain on the board after the player leaves them.

How to Run:
1. Compile using: javac edu/txst/project/*.java
2. Run using: java edu.txst.project.MazeGUI
3. Select Game > Open.
4. Select level2.csv or level3.csv.
5. Use the arrow keys to move.

How to Test:
- Approach an orange tile in the correct direction.
- Attempt to enter it from an incorrect direction.
- Verify that blocked movement does not increase the step count.
- Verify that the directional tile reappears after leaving it.
- Collect coins and reach the exit.

Scoring:
Final Score = (Coins * 5) - Steps

The project also includes four bug fixes, two additional maze levels, and generated Javadoc documentation.