package org.example;

public class PlainGameOfLifeSimulator implements GameOfLifeSimulator {
    @Override
    public void doStep(GameOfLifeBoard golb) {

        int widthBoard = golb.getBoard().size();
        int heightBoard = golb.getBoard().getFirst().size();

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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        else if (obj == null || getClass() != obj.getClass()) return false;
        //Tu chyba trzeba wyjątek rzucić
        return false;
    }
}
