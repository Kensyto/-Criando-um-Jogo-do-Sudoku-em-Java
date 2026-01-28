package com.jules.sudoku.model;

import java.util.List;

public class Board {
    private final List<List<Space>> spaces;

    public Board(List<List<Space>> spaces) {
        this.spaces = spaces;
    }

    public List<List<Space>> getSpaces() {
        return spaces;
    }

    public Space getSpace(int row, int col) {
        return spaces.get(row).get(col);
    }

    public GameStatus getStatus() {
        long totalSpaces = (long) spaces.size() * spaces.get(0).size();
        long filledSpaces = spaces.stream().flatMap(List::stream).filter(s -> s.getValue() != null).count();
        long fixedSpaces = spaces.stream().flatMap(List::stream).filter(Space::isFixed).count();

        if (filledSpaces == fixedSpaces) {
            return GameStatus.NON_STARTED;
        } else if (filledSpaces == totalSpaces) {
            return GameStatus.COMPLETE;
        } else {
            return GameStatus.INCOMPLETE;
        }
    }

    public boolean hasErrors() {
        return spaces.stream()
                .flatMap(List::stream)
                .anyMatch(s -> s.getValue() != null && !s.getValue().equals(s.getExpectedValue()));
    }

    public void reset() {
        spaces.stream().flatMap(List::stream).forEach(Space::clear);
    }

    public boolean isFinished() {
        return getStatus() == GameStatus.COMPLETE && !hasErrors();
    }
}
