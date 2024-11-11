package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class GameOfLifeCellTest {

    PlainGameOfLifeSimulator gameOfLifeSimulator = new PlainGameOfLifeSimulator();
    GameOfLifeBoard gameOfLifeBoardTest = new GameOfLifeBoard(3,3,gameOfLifeSimulator);

    @Test
    void getterTestGameOfLifeCell() {

        GameOfLifeCell [][] testBoard = {
                {new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false)},
                {new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(false)},
                {new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false)},
        };
        gameOfLifeBoardTest.setBoard(testBoard);

        GameOfLifeCell cell = gameOfLifeBoardTest.getCell(0,0);
        cell.updateState(true);
        //Size of cell neighbors should be 8
        Assertions.assertEquals(8, cell.getNeighbors().size());
        Assertions.assertTrue(cell.getCellValue());
    }
}