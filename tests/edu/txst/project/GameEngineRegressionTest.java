package edu.txst.project;

/** Dependency-free regression checks; failures throw AssertionError. */
public class GameEngineRegressionTest {
    private static int checks;

    static void check(boolean condition, String message) {
        checks++;
        if (!condition) throw new AssertionError(message);
    }

    static Board board(int row, int col) {
        Board board = new Board();
        for (int r = 0; r < 6; r++)
            for (int c = 0; c < 10; c++) board.setCell(r, c, 0);
        board.setCell(row, col, 6);
        board.setCell(5, 9, 5);
        return board;
    }

    private static void movementAndCoins() {
        Board board = board(0, 0);
        board.setCell(0, 1, 1);
        board.setCell(1, 0, 2);
        GameEngine engine = new GameEngine(board);
        engine.movePlayer(-1, 0);
        engine.movePlayer(0, -1);
        engine.movePlayer(0, 1);
        check(engine.getSteps() == 0, "Walls and boundaries must not count as steps");
        check(board.getCell(0, 0) == 6, "Blocked moves must preserve player");
        engine.movePlayer(1, 0);
        check(engine.getSteps() == 1 && engine.getCoins() == 1, "Collect coin on successful move");
        engine.movePlayer(-1, 0);
        check(board.getCell(1, 0) == 0, "Collected coin must become floor");
        engine.movePlayer(1, 0);
        check(engine.getSteps() == 3 && engine.getCoins() == 1, "Coin must not be collected twice");
    }

    private static void directionalTiles() {
        int[][] directions = {{0, 1}, {0, -1}, {-1, 0}, {1, 0}};
        for (int tile = 7; tile <= 10; tile++) {
            for (int direction = 0; direction < 4; direction++) {
                int dr = directions[direction][0], dc = directions[direction][1];
                Board board = board(2 - dr, 2 - dc);
                board.setCell(2, 2, tile);
                GameEngine engine = new GameEngine(board);
                engine.movePlayer(dr, dc);
                boolean allowed = direction == tile - 7;
                check(engine.getSteps() == (allowed ? 1 : 0), "Entry rule for tile " + tile);
                check(board.getCell(2, 2) == (allowed ? 6 : tile), "Tile after entry attempt");
                if (allowed) {
                    engine.movePlayer(dr, dc);
                    check(board.getCell(2, 2) == tile, "Directional tile must be restored");
                    check(engine.getSteps() == 2, "Leaving tile must count once");
                }
            }
        }
    }

    private static void victoryAndReset() {
        Board original = board(5, 8);
        Board copy = original.clone();
        GameEngine engine = new GameEngine(copy);
        check(!engine.playerWins(), "No victory before exit");
        engine.movePlayer(0, 1);
        check(engine.playerWins() && engine.getSteps() == 1, "Victory on exit");
        check(original.getCell(5, 8) == 6 && original.getCell(5, 9) == 5,
                "Playing a clone must preserve original board");
        GameEngine reset = new GameEngine(original.clone());
        check(reset.getSteps() == 0 && reset.getCoins() == 0 && !reset.playerWins(),
                "Fresh engine from original must reset game state");
        StepCounter counter = new StepCounter();
        counter.increaseSteps();
        counter.resetSteps();
        check(counter.getSteps() == 0, "StepCounter reset");
    }

    public static void main(String[] args) {
        movementAndCoins();
        directionalTiles();
        victoryAndReset();
        System.out.println("PASS: " + checks + " engine checks");
    }
}
