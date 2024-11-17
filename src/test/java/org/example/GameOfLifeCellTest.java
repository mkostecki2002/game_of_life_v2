package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class GameOfLifeCellTest {

    PlainGameOfLifeSimulator gameOfLifeSimulator = new PlainGameOfLifeSimulator();
    GameOfLifeBoard gameOfLifeBoardTest = new GameOfLifeBoard(3,3,gameOfLifeSimulator);

    @Test
    void getterTestGameOfLifeCell() {

        List<List<GameOfLifeCell>> testBoard = new ArrayList<>(
                Arrays.asList(
                        Arrays.asList(new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false)),
                        Arrays.asList(new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(false)),
                        Arrays.asList(new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false))
                )
        );

        gameOfLifeBoardTest.setBoard(testBoard);

        GameOfLifeCell cell = gameOfLifeBoardTest.getCell(0,0);
        cell.updateState(true);

        //Size of cell neighbors should be 8
        Assertions.assertEquals(8, cell.getNeighbors().size());
        Assertions.assertTrue(cell.getCellValue());
    }

    @Test
    void equalHashCodeTestGameOfLifeCell() {

        List<List<GameOfLifeCell>> testBoard1 = new ArrayList<>(
                Arrays.asList(
                        Arrays.asList(new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false)),
                        Arrays.asList(new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(false)),
                        Arrays.asList(new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false))
                )
        );



        List<List<GameOfLifeCell>> testBoard2 = new ArrayList<>(
                Arrays.asList(
                        Arrays.asList(new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false)),
                        Arrays.asList(new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(false)),
                        Arrays.asList(new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false))
                )
        );

        List<List<GameOfLifeCell>> testBoard3 = new ArrayList<>(
                Arrays.asList(
                        Arrays.asList(new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(false)),
                        Arrays.asList(new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(false)),
                        Arrays.asList(new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false))
                )
        );

        Assertions.assertEquals(testBoard1, testBoard2);
        Assertions.assertNotEquals(testBoard1, testBoard3);

        GameOfLifeCell cellFalse = testBoard1.getFirst().getFirst();
        GameOfLifeCell cellTrue = testBoard1.get(1).getFirst();

        //Same object equals
        Assertions.assertEquals(cellTrue,testBoard1.get(1).getFirst());

        //Same values equals
        Assertions.assertEquals(cellFalse,testBoard1.get(0).get(1));

        //Null object or object from different class not equals
        Assertions.assertNotEquals(cellFalse, null);
        Assertions.assertNotEquals(cellFalse, new Object());
    }
}