package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class GameOfLifeColumnTest {

    PlainGameOfLifeSimulator gameOfLifeSimulator = new PlainGameOfLifeSimulator();
    GameOfLifeBoard gameOfLifeBoardTest = new GameOfLifeBoard(2,3,gameOfLifeSimulator);

    @Test
    void countAliveCellsandDeadCells() {

        List<List<GameOfLifeCell>> testBoard = new ArrayList<>(
                Arrays.asList(
                        Arrays.asList(new GameOfLifeCell(false), new GameOfLifeCell(false)),
                        Arrays.asList(new GameOfLifeCell(false), new GameOfLifeCell(false)),
                        Arrays.asList(new GameOfLifeCell(true), new GameOfLifeCell(false))
                )
        );

        gameOfLifeBoardTest.setBoard(testBoard);

        GameOfLifeColumn colTest = gameOfLifeBoardTest.getColumn(0);

        Assertions.assertEquals(colTest.countAliveCells(),1);
        Assertions.assertEquals(colTest.countDeadCells(),2);
    }
}