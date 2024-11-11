package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class GameOfLifeRowTest {

    PlainGameOfLifeSimulator gameOfLifeSimulator = new PlainGameOfLifeSimulator();
    GameOfLifeBoard gameOfLifeBoardTest = new GameOfLifeBoard(3,2,gameOfLifeSimulator);

    @Test
    void countAliveAndDeadCells() {
        List<List<GameOfLifeCell>> testBoard = new ArrayList<>(
                Arrays.asList(
                        Arrays.asList(new GameOfLifeCell(false), new GameOfLifeCell(false),new GameOfLifeCell(false)),
                        Arrays.asList(new GameOfLifeCell(true), new GameOfLifeCell(true),new GameOfLifeCell(false))
                )
        );

        gameOfLifeBoardTest.setBoard(testBoard);

        GameOfLifeRow rowTest = gameOfLifeBoardTest.getRow(1);

        Assertions.assertEquals(rowTest.countAliveCells(),2);
        Assertions.assertEquals(rowTest.countDeadCells(),1);
    }
}