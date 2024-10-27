package org.example;

import java.util.Random;

public class GameOfLifeBoard {
    private int[][] board;

    public GameOfLifeBoard(int width, int height) {
        Random rand = new Random();
        this.board = new int[width][height];
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                board[j][i] = rand.nextInt(0,1);
            }
        }
    }

    public int[][] getBoard() {
        int widthBoard = board.length;
        int heightBoard = board[0].length;
        int [][] tempBoard = new int[widthBoard][heightBoard];
        for (int i = 0; i < heightBoard; i++) {
            for (int j = 0; j < widthBoard; j++) {
                tempBoard[i][j] = board[i][j];
            }
        }
        return tempBoard;
    }

    public void setBoard(int[][] board) {
        this.board = board;
    }

    public int get(int x, int y) {
        return board[x][y];
    }

    public void set(int x, int y, int value) {
        board[x][y] = value;
    }

    public void doSimulationStep() {
        int boardWidth = board.length;
        int boardHeight = board[0].length;
        boolean [][] tempBoard = new boolean[boardWidth][boardHeight];
        int counterAliveNeighbours = 0;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                for (int k = -1; k < 2; k++) {
                    int tempRow = (i + k + boardHeight) % boardHeight;
                    if (i != tempRow) {
                        if (board[tempRow][j]) {
                            counterAliveNeighbours++;
                        }
                    }
                    if (board[tempRow][(j - 1 + boardWidth) % boardWidth]) {
                        counterAliveNeighbours++;
                    }
                    if (board[tempRow][(j + 1 + boardWidth) % boardWidth]) {
                        counterAliveNeighbours++;
                    }
                }
                if (board[i][j]) {
                    if (counterAliveNeighbours == 2 || counterAliveNeighbours == 3) {
                        tempBoard[i][j] = true;
                    }
                    if (counterAliveNeighbours < 2 || counterAliveNeighbours > 3) {
                        tempBoard[i][j] = false;
                    }
                } else {
                    if (counterAliveNeighbours == 3) {
                        tempBoard[i][j] = true;
                    }
                }
                counterAliveNeighbours = 0;
            }
        }
        board = tempBoard;
    }
}
