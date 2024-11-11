package org.example;

import java.util.ArrayList;
import java.util.List;

public class PlainGameOfLifeSimulator implements GameOfLifeSimulator {
    @Override
    public void doStep(GameOfLifeBoard golb) {

        int widthBoard = golb.getBoard().length;
        int heightBoard = golb.getBoard()[0].length;

        boolean [][] predictBoard = new boolean[widthBoard][heightBoard];

        for (int i = 0; i < widthBoard; i++) {
            for (int j = 0; j < heightBoard; j++) {
                predictBoard[i][j] = golb.getCell(i,j).nextState();
            }
        }

        for (int i = 0; i < widthBoard; i++) {
            for (int j = 0; j < heightBoard; j++) {
                golb.getCell(i,j).updateState(predictBoard[i][j]);
            }
        }
    }
}
