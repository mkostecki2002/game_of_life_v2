package org.example;

import java.util.ArrayList;

public class GameOfLifeRow {

    private int indexOfRow;
    private ArrayList<GameOfLifeCell> row = new ArrayList<>();

    public GameOfLifeRow(int y) {
        this.indexOfRow = y;
    }

    public int getIndexOfRow() {
        return indexOfRow;
    }

    public int countAliveCells() {
        int counter = 0;

        for (GameOfLifeCell cell : row) {
            if (cell.getCellValue()) {
                counter++;
            }
        }
        return counter;
    }

    public int countDeadCells() {
        return row.size() - countAliveCells();
    }

    public ArrayList<GameOfLifeCell> getRow() {
        return row;
    }

    public void add(GameOfLifeCell cell) {
        row.add(cell);
    }
}
