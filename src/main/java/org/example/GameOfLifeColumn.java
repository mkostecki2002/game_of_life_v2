package org.example;

import java.util.List;

public class GameOfLifeColumn {
    private List<GameOfLifeCell> column;

    public GameOfLifeColumn(List<GameOfLifeCell> column) {
        this.column = column;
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

    public String toString() { return "GameOfLifeColumn [alive cells=" + countAliveCells() + ", dead cells=" + countDeadCells() + "]"; }

}