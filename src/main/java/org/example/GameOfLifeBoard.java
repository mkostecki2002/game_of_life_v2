package org.example;

import java.util.Random;

public class GameOfLifeBoard {

    private final GameOfLifeSimulator gols;
    private boolean[][] board;

    public GameOfLifeBoard(int width, int height, GameOfLifeSimulator gols) {
        this.gols = gols;
        Random rand = new Random();
        this.board = new boolean[width][height];
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                board[j][i] = rand.nextBoolean();
            }
        }
    }

    public boolean[][] getBoard() {
        int widthBoard = board.length;
        int heightBoard = board[0].length;
        boolean [][] tempBoard = new boolean[widthBoard][heightBoard];
        for (int i = 0; i < heightBoard; i++) {
            for (int j = 0; j < widthBoard; j++) {
                tempBoard[i][j] = board[i][j];
            }
        }
        return tempBoard;
    }

    public void setBoard(boolean[][] board) {
        this.board = board;
    }

    public boolean get(int x, int y) {
        return board[x][y];
    }

    public void set(int x, int y, boolean value) {
        board[x][y] = value;
    }

    public void doSimulationStep() {
        gols.doStep(this);
    }
}
