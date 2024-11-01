package org.example;

import java.util.ArrayList;

public class GameOfLifeCell {

    private boolean value;
    private GameOfLifeBoard board;
    private GameOfLifeColumn column;
    private GameOfLifeRow row;

    public GameOfLifeCell(boolean value, GameOfLifeBoard board, GameOfLifeRow row, GameOfLifeColumn column) {
        this.value = value;
        this.board = board;
        this.row = row;
        row.add(this);
        this.column = column;
        column.add(this);
    }

    public boolean getCellValue() {
        return value;
    }

    public boolean nextState() {

        int countAlive = 0;
        boolean result = false;
//        int widthBoard = board.getBoard().length;
//        int heightBoard = board.getBoard()[0].length;
        int widthBoard = row.getRow().size();
        int heightBoard = column.getColumn().size();
        int x = column.getX();
        int y = row.getY();

        for (int i=-1; i<2; i++) {
            for (int j=-1; j<2; j++) {
                if (i == 0 && j == 0) {
                    continue;
                }
                if (board.get((x+i+widthBoard) % widthBoard,((y+j+heightBoard) % heightBoard))){
                    countAlive++;
                }
            }
        }
        if (value) {
            if (countAlive == 2 || countAlive == 3) {
               result = true;
            }
            if (countAlive < 2 || countAlive > 3) {
                result = false;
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
