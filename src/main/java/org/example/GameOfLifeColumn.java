package org.example;

import java.util.ArrayList;

public class GameOfLifeColumn {

    private int x;
    private GameOfLifeBoard golb;
    private ArrayList<GameOfLifeCell> column = new ArrayList<>();

    public GameOfLifeColumn(int x, GameOfLifeBoard golb) {
        this.x = x;
    }

    public int getX() {
        return x;
    }

    public int countAliveCells() {
//        int heightBoard = golb.getBoard()[0].length;
        int counter = 0;
//        for (int i = 0; i < heightBoard; i++) {
//           if(golb.get(x,i)){
//               counter++;
//           }
//        }
        for (GameOfLifeCell cell : column) {
            if (cell.getCellValue()){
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
