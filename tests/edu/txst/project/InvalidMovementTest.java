package edu.txst.project;

/** Regressions for calls outside the four single-cell arrow-key moves. */
public class InvalidMovementTest {
    public static void main(String[] args) {
        int[][] invalid = {{0, 0}, {1, 1}, {-1, -1}, {1, -1}, {-1, 1},
                {0, 2}, {0, -2}, {2, 0}, {-2, 0},
                {Integer.MIN_VALUE, 0}, {0, Integer.MAX_VALUE}};
        for (int[] move : invalid) {
            Board board = GameEngineRegressionTest.board(2, 2);
            board.setCell(2, 3, 2);
            Board before = board.clone();
            GameEngine engine = new GameEngine(board);
            engine.movePlayer(move[0], move[1]);
            GameEngineRegressionTest.check(engine.getSteps() == 0 && engine.getCoins() == 0
                    && !engine.playerWins(), "Invalid move must preserve engine state: "
                    + move[0] + "," + move[1]);
            for (int r = 0; r < 6; r++)
                for (int c = 0; c < 10; c++)
                    GameEngineRegressionTest.check(board.getCell(r, c) == before.getCell(r, c),
                            "Invalid move must preserve every tile");
            engine.movePlayer(0, 1);
            engine.movePlayer(0, 1);
            GameEngineRegressionTest.check(engine.getSteps() == 2 && engine.getCoins() == 1,
                    "Valid movement must still work after rejected call");
            GameEngineRegressionTest.check(board.getCell(2, 2) == 0 && board.getCell(2, 3) == 0
                    && board.getCell(2, 4) == 6, "No ghost player or restored coin");
        }
        System.out.println("PASS: all 11 invalid vectors leave state unchanged");
    }
}
