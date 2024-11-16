package org.example;

import java.util.List;

public class GameOfLifeRow {
    private List<GameOfLifeCell> row;

    public GameOfLifeRow(List<GameOfLifeCell> row) {
        this.row = row;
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
        return row.size() - this.countAliveCells();
    }

    public String toString() { return "GameOfLifeRow [alive cells=" + countAliveCells() + ", dead cells=" + countDeadCells() + "]"; }
}
