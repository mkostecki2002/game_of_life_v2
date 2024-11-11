package org.example;

import java.util.ArrayList;
import java.util.List;

public class GameOfLifeCell {

    private boolean value;
    private List<GameOfLifeCell> neighbors = new ArrayList<>();

    public GameOfLifeCell(boolean value) {
        this.value = value;
    }

    public boolean getCellValue() {
        return value;
    }

    public List<GameOfLifeCell> getNeighbors() {
        return neighbors;
    }

    public void setNeighbors(List<GameOfLifeCell> neighbors) {
        this.neighbors = neighbors;
    }

    public boolean nextState() {

        int countAlive = 0;
        boolean result = false;

        for (GameOfLifeCell neighbor : neighbors) {
            if (neighbor.getCellValue()) {
                countAlive++;
            }
        }

        if (value) {
            if (countAlive == 2 || countAlive == 3) {
               result = true;
            }
        } else {
            if (countAlive == 3) {
                result = true;
            }
        }
        return result;
    }

    public void updateState(boolean newState) {
        value = newState;
    }
}
