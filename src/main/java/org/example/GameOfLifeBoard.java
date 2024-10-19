package org.example;

import java.util.Random;

public class GameOfLifeBoard {
    private boolean[][] board;

    public GameOfLifeBoard(int width, int height) {
        Random rand = new Random();
        this.board = new boolean[width][height];
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                board[j][i] = rand.nextBoolean();
            }
        }
    }

    public boolean[][] getBoard() {
        int heightBoard = board.length;
        int widthBoard = board[0].length;
        boolean [][] tempBoard = new boolean[heightBoard][widthBoard];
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

    public void doStep() {
        int boardWidth = board.length;
        int boardHeight = board[0].length;
        boolean [][] tempBoard = new boolean[boardWidth][boardHeight];
        int counterAliveNeighbours = 0;
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[i].length; j++){
                for (int k = -1; k < 2; k++) {
                    int temp = (i + k + boardHeight) % boardHeight;
                    if (i != temp) {
                        if (board[temp][j]) {
                            counterAliveNeighbours++;
                        }
                    }
                    if (board[temp][(j - 1 + boardWidth) % boardWidth]) {
                        counterAliveNeighbours++;
                    }
                    if (board[temp][(j + 1 + boardWidth) % boardWidth]) {
                        counterAliveNeighbours++;
                    }
                }
                if(board[i][j]){
                    if (counterAliveNeighbours == 2 || counterAliveNeighbours == 3) {
                        tempBoard[i][j] = true;
                    };
                    if (counterAliveNeighbours < 2 || counterAliveNeighbours > 3) {
                        tempBoard[i][j] = false;
                    }
                } else if (!board[i][j]) {
                    if (counterAliveNeighbours == 3){
                        tempBoard[i][j] = true;
                    }
                } else {
                    tempBoard[i][j] = board[i][j];
                }
                counterAliveNeighbours = 0;
            }
        }
        board = tempBoard;
    }
}
