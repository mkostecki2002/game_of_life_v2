package org.example;

import java.util.ArrayList;
import java.util.Random;

public class GameOfLifeBoard {

    private final GameOfLifeSimulator gols;
    private GameOfLifeCell[][] board;
    private ArrayList<GameOfLifeColumn> columns = new ArrayList<>();
    private ArrayList<GameOfLifeRow> rows = new ArrayList<>();

    public GameOfLifeBoard(int width, int height, GameOfLifeSimulator gols) {
        this.gols = gols;
        Random rand = new Random();
        this.board = new GameOfLifeCell[width][height];
        for (int i = 0; i < height; i++) {
            rows.add(new GameOfLifeRow(i));
            for (int j = 0; j < width; j++) {
                if (i == 0) {
                    columns.add(new GameOfLifeColumn(j));
                }
                GameOfLifeCell cell = new GameOfLifeCell(rand.nextBoolean(),this,rows.get(i),columns.get(j));
                board[j][i] = cell;
            }
        }
    }

    public GameOfLifeCell[][] getBoard() {
        int widthBoard = board.length;
        int heightBoard = board[0].length;
        GameOfLifeCell [][] tempBoard = new GameOfLifeCell[widthBoard][heightBoard];
        for (int i = 0; i < heightBoard; i++) {
            for (int j = 0; j < widthBoard; j++) {
                tempBoard[i][j] = board[i][j];
            }
        }
        return tempBoard;
    }

    public void setBoard(GameOfLifeCell[][] board) {
        this.board = board;
    }

    public boolean get(int x, int y) {
        return board[x][y].getCellValue();
    }

    public void set(int x, int y, boolean value) {
        board[x][y].updateState(value);
    }

    public void doSimulationStep() {
        gols.doStep(this);
    }

    public GameOfLifeCell getCell(int x, int y) {
        GameOfLifeCell cell = board[x][y];
        return cell;
    }

    public GameOfLifeRow getRow(int y) {
        return rows.get(y);
    }

    public GameOfLifeColumn getColumn(int x) {
        return columns.get(x);
    }
}
