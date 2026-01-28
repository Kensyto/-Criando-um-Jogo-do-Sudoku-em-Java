package com.jules.sudoku.util;

import java.util.HashMap;
import java.util.Map;

public class GameConfig {

    public static Map<String, String> getEasyGame() {
        Map<String, String> config = new HashMap<>();
        // Simple Sudoku puzzle
        // 0: empty, but we need the expected value.
        // Format: "row,col" -> "expected,fixed"
        int[][] solution = {
            {5, 3, 4, 6, 7, 8, 9, 1, 2},
            {6, 7, 2, 1, 9, 5, 3, 4, 8},
            {1, 9, 8, 3, 4, 2, 5, 6, 7},
            {8, 5, 9, 7, 6, 1, 4, 2, 3},
            {4, 2, 6, 8, 5, 3, 7, 9, 1},
            {7, 1, 3, 9, 2, 4, 8, 5, 6},
            {9, 6, 1, 5, 3, 7, 2, 8, 4},
            {2, 8, 7, 4, 1, 9, 6, 3, 5},
            {3, 4, 5, 2, 8, 6, 1, 7, 9}
        };

        boolean[][] fixed = {
            {true, true, false, false, true, false, false, false, false},
            {true, false, false, true, true, true, false, false, false},
            {false, true, true, false, false, false, false, true, false},
            {true, false, false, false, true, false, false, false, true},
            {true, false, false, true, false, true, false, false, true},
            {true, false, false, false, true, false, false, false, true},
            {false, true, false, false, false, false, true, true, false},
            {false, false, false, true, true, true, false, false, true},
            {false, false, false, false, true, false, false, true, true}
        };

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                config.put(r + "," + c, solution[r][c] + "," + fixed[r][c]);
            }
        }
        return config;
    }
}
