package org.example.data;

import java.io.Serializable;

public class PlainGameOfLifeSimulator implements GameOfLifeSimulator, Serializable {
    @Override
    public void doStep(GameOfLifeBoard golb) {

        int heightBoard = golb.getBoard().size();
        int widthBoard = golb.getBoard().getFirst().size();

        boolean[][] predictBoard = new boolean[widthBoard][heightBoard];

        for (int i = 0; i < widthBoard; i++) {
            for (int j = 0; j < heightBoard; j++) {
                predictBoard[i][j] = golb.getCell(i, j).nextState();
            }
        }

        for (int i = 0; i < widthBoard; i++) {
            for (int j = 0; j < heightBoard; j++) {
                golb.getCell(i, j).setValue(predictBoard[i][j]);
            }
        }
    }
}
