package org.example;

import java.util.*;

public class GameOfLifeBoard {
    private final GameOfLifeSimulator gols;
    //Lista w liscie oraz metoda unmodifiableList dla Collections
    private GameOfLifeCell[][] board;
    //private List<List<GameOfLifeCell>> board;

    public GameOfLifeBoard(int width, int height, GameOfLifeSimulator gols) {
        this.gols = gols;
        Random rand = new Random();
        this.board = new GameOfLifeCell[height][width];

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                board[i][j] = new GameOfLifeCell(rand.nextBoolean());
            }
        }
        this.initializeNeighbors(width, height);
    }

    public void initializeNeighbors(int width, int height) {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                List<GameOfLifeCell> neighbors = new ArrayList<>(8);
                for (int k = -1; k < 2; k++) {
                    int tempRow = (i + k + height) % height;
                    if (i != tempRow) {
                        neighbors.add(board[tempRow][j]);
                    }
                    neighbors.add(board[tempRow][(j + 1 + width) % width]);
                    neighbors.add(board[tempRow][(j - 1 + width) % width]);
                }
                board[i][j].setNeighbors(neighbors);
            }
        }
    }

    public GameOfLifeCell[][] getBoard() {
        int heightBoard = board.length;
        int widthBoard = board[0].length;
        GameOfLifeCell [][] tempBoard = new GameOfLifeCell[heightBoard][widthBoard];
        for (int i = 0; i < heightBoard; i++) {
            for (int j = 0; j < widthBoard; j++) {
                tempBoard[j][i] = board[j][i];
            }
        }
        return tempBoard;
    }

    public void setBoard(GameOfLifeCell[][] board) {
        this.board = board;
        this.initializeNeighbors(board[0].length, board.length);
    }

    public boolean get(int x, int y) {
        return board[y][x].getCellValue();
    }

    public void set(int x, int y, boolean value) {
        board[y][x].updateState(value);
    }

    public void doSimulationStep() {
        gols.doStep(this);
    }

    public GameOfLifeCell getCell(int x, int y) {
        GameOfLifeCell cell = board[y][x];
        return cell;
    }

    public GameOfLifeRow getRow(int y) {
        List<GameOfLifeCell> rowList = new ArrayList<>();
        for (int i = 0; i < board[0].length; i++) {
            rowList.add(this.getCell(i,y));
        }
        return new GameOfLifeRow(rowList);
    }

    public GameOfLifeColumn getColumn(int x) {
        List<GameOfLifeCell> colList = new ArrayList<>();
        for (int i = 0; i < board.length; i++) {
            colList.add(this.getCell(x,i));
        }
        return new GameOfLifeColumn(colList);
    }
}
