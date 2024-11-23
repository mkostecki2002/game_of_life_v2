package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        GameOfLifeBoardDaoFactory daoFactory = new GameOfLifeBoardDaoFactory();
        GameOfLifeBoard b1 = new GameOfLifeBoard(5,5, new PlainGameOfLifeSimulator());
        FileGameOfLifeBoardDao dao1 = daoFactory.getFileGameOfLifeBoardDao("src/test/resources/GameOfLifeBoardTest1" +
                ".dat");
        FileGameOfLifeBoardDao dao2 = daoFactory.getFileGameOfLifeBoardDao("src/test/resources/GameOfLifeBoardTest2" +
                ".dat");
        FileGameOfLifeBoardDao dao3 = daoFactory.getFileGameOfLifeBoardDao("src/test/resources/GameOfLifeBoardTest3" +
                ".dat");

        List<List<GameOfLifeCell>> testBoard1 =
                new ArrayList<>(Arrays.asList(
                        Arrays.asList(new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(true)),
                        Arrays.asList(new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(true), new GameOfLifeCell(true)),
                        Arrays.asList(new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(false)),
                        Arrays.asList(new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(true)),
                        Arrays.asList(new GameOfLifeCell(true), new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(true))
                ));
        b1.setBoard(testBoard1);

        GameOfLifeBoard b2 = new GameOfLifeBoard(5,5, new PlainGameOfLifeSimulator());
        List<List<GameOfLifeCell>> testBoard2 = b2.getBoard();

        GameOfLifeBoard b3 = new GameOfLifeBoard(5,5, new PlainGameOfLifeSimulator());
        b3.setBoard(testBoard2);

        dao1.write(b1);
        dao2.write(b2);
        dao3.write(b3);
    }
}
