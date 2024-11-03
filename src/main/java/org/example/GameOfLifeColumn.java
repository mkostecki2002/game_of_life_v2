package org.example;

import java.util.ArrayList;

public class GameOfLifeColumn {

    private int indexOfColumn;
    private ArrayList<GameOfLifeCell> column = new ArrayList<>();

    public GameOfLifeColumn(int x) {
        this.indexOfColumn = x;
    }

    public int getIndexOfColumn() {
        return indexOfColumn;
    }

    public int countAliveCells() {
        int counter = 0;

        for (GameOfLifeCell cell : column) {
            if (cell.getCellValue()) {
                counter++;
            }
        }
        return counter;
    }

    public int countDeadCells() {
        return column.size() - countAliveCells();
    }

    public ArrayList<GameOfLifeCell> getColumn() {
        return column;
    }

    public void add(GameOfLifeCell cell) {
        column.add(cell);
    }
}
