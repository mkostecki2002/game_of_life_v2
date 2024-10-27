package org.example;

public class PlainGameOfLifeSimulator implements GameOfLifeSimulator {
    @Override
    public void doStep(GameOfLifeBoard golb) {
        boolean [][] board = golb.getBoard();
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
        golb.setBoard(tempBoard);
    }
}
