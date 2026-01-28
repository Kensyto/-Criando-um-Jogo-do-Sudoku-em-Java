package com.jules.sudoku.service;

import com.jules.sudoku.model.Board;
import com.jules.sudoku.model.Space;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BoardService {
    private final Board board;
    private static final int BOARD_SIZE = 9;

    public BoardService(Map<String, String> config) {
        this.board = new Board(initBoard(config));
    }

    private List<List<Space>> initBoard(Map<String, String> config) {
        List<List<Space>> rows = new ArrayList<>();
        for (int i = 0; i < BOARD_SIZE; i++) {
            List<Space> row = new ArrayList<>();
            for (int j = 0; j < BOARD_SIZE; j++) {
                String key = i + "," + j;
                String val = config.get(key);
                if (val == null) {
                    // Default to something if missing, though it shouldn't be
                    row.add(new Space(0, false));
                } else {
                    String[] parts = val.split(",");
                    int expected = Integer.parseInt(parts[0]);
                    boolean fixed = Boolean.parseBoolean(parts[1]);
                    row.add(new Space(expected, fixed));
                }
            }
            rows.add(row);
        }
        return rows;
    }

    public Board getBoard() {
        return board;
    }
}
