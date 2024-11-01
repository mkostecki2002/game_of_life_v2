package org.example;

import java.util.ArrayList;

public class GameOfLifeRow {

    private int y;
    private GameOfLifeBoard golb;
    private ArrayList<GameOfLifeCell> row = new ArrayList<>();

    public GameOfLifeRow(int y, GameOfLifeBoard golb) {
        this.y = y;
        this.golb = golb;
    }

    public int getY() {
        return y;
    }

    public int countAliveCells() {
//        int widthBoard = golb.getBoard().length;
        int counter = 0;
//        for (int i = 0; i < widthBoard; i++) {
//            if (golb.get(i,y)) {
//                counter++;
//            }
//        }
        for (GameOfLifeCell cell : row) {
            if (cell.getCellValue()){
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
