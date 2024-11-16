package org.example;

import org.apache.commons.lang3.builder.EqualsBuilder;

import java.util.List;
import java.util.Objects;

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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        return new EqualsBuilder().append(row,((GameOfLifeRow) obj).row).isEquals();
    }

    public String toString() { return "GameOfLifeRow [alive cells=" + countAliveCells() + ", dead cells=" + countDeadCells() + "]"; }
}
