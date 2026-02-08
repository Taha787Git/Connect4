package com.connect4;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Connect4Frame extends JFrame {

    private final int ROWS = 6;
    private final int COLS = 7;
    private final JButton[][] buttons = new JButton[ROWS][COLS];
    private int currentPlayer = 1; // 1 = Rot, 2 = Gelb

    public Connect4Frame() {
        setTitle("Connect 4");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(ROWS, COLS));

        // Buttons erstellen
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                JButton button = new JButton();
                button.setBackground(Color.WHITE);
                button.setOpaque(true);
                button.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                final int col = c; // für ActionListener
                button.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        dropDisc(col);
                    }
                });
                buttons[r][c] = button;
                panel.add(button);
            }
        }

        add(panel);
        setVisible(true);
    }

    private void dropDisc(int col) {
        for (int r = ROWS - 1; r >= 0; r--) {
            if (buttons[r][col].getBackground() == Color.WHITE) {
                buttons[r][col].setBackground(currentPlayer == 1 ? Color.RED : Color.YELLOW);
                if (checkWin(r, col)) {
                    JOptionPane.showMessageDialog(this, "Spieler " + currentPlayer + " gewinnt!");
                    resetBoard();
                }
                currentPlayer = 3 - currentPlayer; // Spieler wechseln
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "Spalte voll!");
    }

    private boolean checkWin(int row, int col) {
        Color color = buttons[row][col].getBackground();
        return (checkDirection(row, col, 1, 0, color) + checkDirection(row, col, -1, 0, color) > 2) || // vertikal
                (checkDirection(row, col, 0, 1, color) + checkDirection(row, col, 0, -1, color) > 2) || // horizontal
                (checkDirection(row, col, 1, 1, color) + checkDirection(row, col, -1, -1, color) > 2) || // diagonal \
                (checkDirection(row, col, 1, -1, color) + checkDirection(row, col, -1, 1, color) > 2);   // diagonal /
    }

    private int checkDirection(int row, int col, int dr, int dc, Color color) {
        int count = 0;
        int r = row + dr;
        int c = col + dc;
        while (r >= 0 && r < ROWS && c >= 0 && c < COLS && buttons[r][c].getBackground() == color) {
            count++;
            r += dr;
            c += dc;
        }
        return count;
    }

    private void resetBoard() {
        for (int r = 0; r < ROWS; r++)
            for (int c = 0; c < COLS; c++)
                buttons[r][c].setBackground(Color.WHITE);
        currentPlayer = 1;
    }
}
