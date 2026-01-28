package com.jules.sudoku;

import com.jules.sudoku.ui.SudokuUI;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SudokuUI().setVisible(true);
        });
    }
}
