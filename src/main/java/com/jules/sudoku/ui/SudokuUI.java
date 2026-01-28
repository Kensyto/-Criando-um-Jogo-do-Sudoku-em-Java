package com.jules.sudoku.ui;

import com.jules.sudoku.model.Board;
import com.jules.sudoku.model.Space;
import com.jules.sudoku.service.BoardService;
import com.jules.sudoku.util.GameConfig;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class SudokuUI extends JFrame {
    private final BoardService boardService;
    private final JTextField[][] fields = new JTextField[9][9];

    public SudokuUI() {
        this.boardService = new BoardService(GameConfig.getEasyGame());

        setTitle("Sudoku Game - Jules");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        initGrid();
        initButtons();

        pack();
        setLocationRelativeTo(null);
    }

    private void initGrid() {
        JPanel boardPanel = new JPanel(new GridLayout(3, 3));
        boardPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        for (int rowGroup = 0; rowGroup < 3; rowGroup++) {
            for (int colGroup = 0; colGroup < 3; colGroup++) {
                boardPanel.add(createSector(rowGroup, colGroup));
            }
        }

        add(boardPanel, BorderLayout.CENTER);
    }

    private JPanel createSector(int rowGroup, int colGroup) {
        JPanel sector = new JPanel(new GridLayout(3, 3));
        sector.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                int row = rowGroup * 3 + r;
                int col = colGroup * 3 + c;

                Space space = boardService.getBoard().getSpace(row, col);
                JTextField field = new JTextField();
                fields[row][col] = field;

                field.setHorizontalAlignment(JTextField.CENTER);
                field.setFont(new Font("Arial", Font.BOLD, 20));
                field.setPreferredSize(new Dimension(50, 50));

                if (space.isFixed()) {
                    field.setText(String.valueOf(space.getValue()));
                    field.setEditable(false);
                    field.setBackground(Color.LIGHT_GRAY);
                } else {
                    field.addKeyListener(new KeyAdapter() {
                        @Override
                        public void keyReleased(KeyEvent e) {
                            String text = field.getText();
                            if (text.length() > 1) {
                                field.setText(text.substring(0, 1));
                            }
                            updateBoard(row, col, field.getText());
                        }
                    });
                }
                sector.add(field);
            }
        }
        return sector;
    }

    private void updateBoard(int row, int col, String text) {
        try {
            if (text == null || text.isEmpty()) {
                boardService.getBoard().getSpace(row, col).clear();
            } else {
                int val = Integer.parseInt(text);
                if (val >= 1 && val <= 9) {
                    boardService.getBoard().getSpace(row, col).setValue(val);
                } else {
                    fieldError(row, col);
                }
            }
        } catch (NumberFormatException e) {
            fieldError(row, col);
        }
    }

    private void fieldError(int row, int col) {
        fields[row][col].setText("");
        boardService.getBoard().getSpace(row, col).clear();
    }

    private void initButtons() {
        JPanel buttonPanel = new JPanel();

        JButton checkButton = new JButton("Verificar Status");
        checkButton.addActionListener(e -> {
            Board board = boardService.getBoard();
            if (board.hasErrors()) {
                JOptionPane.showMessageDialog(this, "Existem erros no tabuleiro!", "Status", JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Tudo certo até agora! Status: " + board.getStatus().getLabel(), "Status", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        JButton finishButton = new JButton("Finalizar Jogo");
        finishButton.addActionListener(e -> {
            if (boardService.getBoard().isFinished()) {
                JOptionPane.showMessageDialog(this, "Parabéns! Você venceu!", "Fim de Jogo", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "O jogo ainda não está completo ou possui erros.", "Fim de Jogo", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton resetButton = new JButton("Reiniciar");
        resetButton.addActionListener(e -> {
            boardService.getBoard().reset();
            for (int r = 0; r < 9; r++) {
                for (int c = 0; c < 9; c++) {
                    if (!boardService.getBoard().getSpace(r, c).isFixed()) {
                        fields[r][c].setText("");
                    }
                }
            }
        });

        JButton instructionsButton = new JButton("Instruções");
        instructionsButton.addActionListener(e -> {
            String msg = """
                    Regras do Sudoku:
                    1. Cada linha deve conter os números de 1 a 9 sem repetição.
                    2. Cada coluna deve conter os números de 1 a 9 sem repetição.
                    3. Cada setor 3x3 deve conter os números de 1 a 9 sem repetição.

                    Dica: No nosso jogo, os números em cinza são fixos. Preencha os outros!
                    """;
            JOptionPane.showMessageDialog(this, msg, "Instruções", JOptionPane.INFORMATION_MESSAGE);
        });

        buttonPanel.add(checkButton);
        buttonPanel.add(finishButton);
        buttonPanel.add(resetButton);
        buttonPanel.add(instructionsButton);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SudokuUI().setVisible(true);
        });
    }
}
