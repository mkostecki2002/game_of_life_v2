package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class GameOfLifeRowTest {

    PlainGameOfLifeSimulator gameOfLifeSimulator = new PlainGameOfLifeSimulator();
    GameOfLifeBoard gameOfLifeBoardTest = new GameOfLifeBoard(3,2,gameOfLifeSimulator);

    @Test
    void countAliveAndDeadCells() {
        GameOfLifeCell [][] testBoard = {
                {new GameOfLifeCell(false),
                        new GameOfLifeCell(false),
                        new GameOfLifeCell(false),},
                {new GameOfLifeCell(true),
                        new GameOfLifeCell(true),
                        new GameOfLifeCell(false)},
        };
        gameOfLifeBoardTest.setBoard(testBoard);

        GameOfLifeRow rowTest = gameOfLifeBoardTest.getRow(1);

        Assertions.assertEquals(rowTest.countAliveCells(),2);
        Assertions.assertEquals(rowTest.countDeadCells(),1);
    }
}