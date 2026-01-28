package com.jules.sudoku.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

public class BoardTest {

    @Test
    public void testSpaceLogic() {
        Space space = new Space(5, true);
        assertEquals(5, space.getValue());
        assertTrue(space.isFixed());
        space.setValue(3);
        assertEquals(5, space.getValue(), "Fixed space value should not change");

        Space flexible = new Space(5, false);
        assertNull(flexible.getValue());
        flexible.setValue(3);
        assertEquals(3, flexible.getValue());
        flexible.clear();
        assertNull(flexible.getValue());
    }

    @Test
    public void testBoardStatus() {
        List<List<Space>> spaces = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            List<Space> row = new ArrayList<>();
            for (int j = 0; j < 9; j++) {
                row.add(new Space(i + 1, true)); // All fixed
            }
            spaces.add(row);
        }
        Board board = new Board(spaces);
        assertEquals(GameStatus.NON_STARTED, board.getStatus());

        // Change one flexible space
        spaces.get(0).set(0, new Space(1, false));
        board = new Board(spaces);
        assertEquals(GameStatus.NON_STARTED, board.getStatus());

        board.getSpace(0, 0).setValue(1);
        assertEquals(GameStatus.COMPLETE, board.getStatus());

        board.getSpace(0, 0).setValue(2);
        assertTrue(board.hasErrors());
    }
}
