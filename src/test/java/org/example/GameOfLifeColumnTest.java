package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GameOfLifeColumnTest {

    PlainGameOfLifeSimulator gameOfLifeSimulator = new PlainGameOfLifeSimulator();
    GameOfLifeBoard gameOfLifeBoardTest = new GameOfLifeBoard(2,3,gameOfLifeSimulator);

    @Test
    void countAliveCellsandDeadCells() {

        GameOfLifeCell [][] testBoard = {
                {new GameOfLifeCell(false), new GameOfLifeCell(false)},
                {new GameOfLifeCell(false), new GameOfLifeCell(false)},
                {new GameOfLifeCell(true), new GameOfLifeCell(false)}
        };

        gameOfLifeBoardTest.setBoard(testBoard);

        GameOfLifeColumn colTest = gameOfLifeBoardTest.getColumn(0);

        Assertions.assertEquals(colTest.countAliveCells(),1);
        Assertions.assertEquals(colTest.countDeadCells(),2);
    }
}