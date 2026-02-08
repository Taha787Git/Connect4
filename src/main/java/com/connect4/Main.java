package com.connect4;

public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            new Connect4Frame();
        });
    }
}
