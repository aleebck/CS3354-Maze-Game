package edu.txst.project;
/**
 * Manages maze movement, coin collection, step counts and victory detection.
 */
public class GameEngine {
	private Board board;
	private int playerRow;
	private int playerCol;
	private int exitRow;
	private int exitCol;
	private StepCounter stepCounter = new StepCounter();
	private int coins = 0;

	// Cell Type Constants
	private static final int FLOOR = 0;
	private static final int WALL = 1;
	private static final int COIN = 2;
	private static final int EXIT = 5;
	private static final int PLAYER = 6;
	private static final int RIGHT_ONLY = 7;
	private static final int LEFT_ONLY = 8;
	private static final int UP_ONLY = 9;
	private static final int DOWN_ONLY = 10;

	private int previousTile = FLOOR;
	/**
	 * Initializes the engine and locates the player and exit.
	 *
	 * @param board the board used by the game
	 */
	public GameEngine(Board board) {
		this.board = board;
		findPlayer();
		findExit();
	}

	private boolean canEnter(int tile, int dRow, int dCol) {
		switch (tile) {
			case RIGHT_ONLY:
				return dRow == 0 && dCol == 1;

			case LEFT_ONLY:
				return dRow == 0 && dCol == -1;

			case UP_ONLY:
				return dRow == -1 && dCol == 0;

			case DOWN_ONLY:
				return dRow == 1 && dCol == 0;

			default:
				return true;
		}
	}
	/**
	 * Returns the number of successful moves.
	 *
	 * @return the current step count
	 */
	public int getSteps() {
    	return stepCounter.getSteps();
	}
	/**
	 * Returns the number of collected coins.
	 *
	 * @return the current coin count
	 */
	public int getCoins() {
		return coins;
	}
	/**
	 * Checks whether the player has reached the exit.
	 *
	 * @return true if the player is at the exit
	 */
	public boolean playerWins() {
		return playerRow == exitRow && playerCol == exitCol;
	}

	private void findPlayer() {
		for (int r = 0; r < 6; r++) {
			for (int c = 0; c < 10; c++) {
				if (board.getCell(r, c) == PLAYER) {
					playerRow = r;
					playerCol = c;
					return;
				}
			}
		}
	}
	private void findExit() {
		for (int r = 0; r < 6; r++) {
			for (int c = 0; c < 10; c++) {
				if (board.getCell(r, c) == EXIT) {
					exitRow = r;
					exitCol = c;
					return;
				}
			}
		}
	}
	/**
	 * Attempts to move the player, respecting walls and directional tiles.
	 * Successful moves update the counters and restore the previous tile.
	 * Calls other than a single horizontal or vertical step are ignored.
	 *
	 * @param dRow Change in row (-1, 0, 1)
	 * @param dCol Change in column (-1, 0, 1)
	 */
	public void movePlayer(int dRow, int dCol) {
		if (!((dRow == 0 && (dCol == -1 || dCol == 1))
				|| (dCol == 0 && (dRow == -1 || dRow == 1)))) {
			return;
		}

		int targetRow = playerRow + dRow;
		int targetCol = playerCol + dCol;
		int targetCell = board.getCell(targetRow, targetCol);

		// Check for Walls or Out of Bounds
		if (targetCell == WALL || targetCell == -1) {
			return; // Movement blocked
		}

		// Check directional tile restrictions
		if (!canEnter(targetCell, dRow, dCol)) {
			return;
		}

		// Count successful movement
    	stepCounter.increaseSteps();

		// Collect a coin
		if (targetCell == COIN) {
			coins++;
		}

		// Restore the tile underneath the player
		board.setCell(playerRow, playerCol, previousTile);

		// Remember the next tile, except collected coins
	    previousTile = (targetCell == COIN) ? FLOOR : targetCell;

		playerRow = targetRow;
		playerCol = targetCol;

		board.setCell(playerRow, playerCol, PLAYER);
	}
}
