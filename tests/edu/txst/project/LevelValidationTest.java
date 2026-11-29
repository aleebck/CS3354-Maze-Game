package edu.txst.project;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Set;

/** Checks shipped level structure and finds and plays a legal winning route. */
public class LevelValidationTest {
    private static final int[][] MOVES = {{0, 1}, {0, -1}, {-1, 0}, {1, 0}};
    private static final String LETTERS = "RLUD";
    private static final Set<Integer> TILES = Set.of(0, 1, 2, 5, 6, 7, 8, 9, 10);

    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    private static void validate(Path path) throws Exception {
        List<String> lines = Files.readAllLines(path);
        check(lines.size() == 6, path + ": expected six rows");
        int[][] grid = new int[6][10];
        int players = 0, exits = 0, startRow = -1, startCol = -1;
        for (int r = 0; r < 6; r++) {
            String[] cells = lines.get(r).split(",", -1);
            check(cells.length == 10, path + ": expected ten columns at row " + r);
            for (int c = 0; c < 10; c++) {
                int tile = Integer.parseInt(cells[c].trim());
                check(TILES.contains(tile), path + ": unsupported tile " + tile);
                grid[r][c] = tile;
                if (tile == 6) { players++; startRow = r; startCol = c; }
                if (tile == 5) exits++;
            }
        }
        check(players == 1 && exits == 1, path + ": expected one player and one exit");
        // Only position is needed: coins do not change movement legality.
        ArrayDeque<int[]> queue = new ArrayDeque<>();
        boolean[][] seen = new boolean[6][10];
        String[][] routes = new String[6][10];
        queue.add(new int[]{startRow, startCol});
        seen[startRow][startCol] = true;
        routes[startRow][startCol] = "";
        String solution = null;
        while (!queue.isEmpty()) {
            int[] position = queue.remove();
            int r = position[0], c = position[1];
            if (grid[r][c] == 5) { solution = routes[r][c]; break; }
            for (int d = 0; d < 4; d++) {
                int nr = r + MOVES[d][0], nc = c + MOVES[d][1];
                if (nr < 0 || nr >= 6 || nc < 0 || nc >= 10 || seen[nr][nc]) continue;
                int tile = grid[nr][nc];
                if (tile == 1 || (tile >= 7 && tile <= 10 && tile - 7 != d)) continue;
                seen[nr][nc] = true;
                routes[nr][nc] = routes[r][c] + LETTERS.charAt(d);
                queue.add(new int[]{nr, nc});
            }
        }
        check(solution != null, path + ": no legal route to exit");
        GameEngine engine = new GameEngine(new CSVBoardLoader().load(path.toString()));
        for (char letter : solution.toCharArray()) {
            int d = LETTERS.indexOf(letter);
            engine.movePlayer(MOVES[d][0], MOVES[d][1]);
        }
        check(engine.playerWins(), path + ": engine must reach exit along computed route");
        check(engine.getSteps() == solution.length(), path + ": route step count");
        System.out.println("PASS: " + path.getFileName() + " route=" + solution
                + " steps=" + engine.getSteps() + " coins=" + engine.getCoins());
    }

    public static void main(String[] args) throws Exception {
        for (int level = 1; level <= 3; level++)
            validate(Path.of("edu", "txst", "project", "level" + level + ".csv"));
    }
}
