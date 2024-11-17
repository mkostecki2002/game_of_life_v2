package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class GameOfLifeColumnTest {

    PlainGameOfLifeSimulator gameOfLifeSimulator = new PlainGameOfLifeSimulator();
    GameOfLifeBoard gameOfLifeBoardTest = new GameOfLifeBoard(3,3,gameOfLifeSimulator);

    @Test
    void countAliveCellsandDeadCells() {

        List<List<GameOfLifeCell>> testBoard = new ArrayList<>(
                Arrays.asList(
                        Arrays.asList(new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(true)),
                        Arrays.asList(new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(true)),
                        Arrays.asList(new GameOfLifeCell(true), new GameOfLifeCell(true), new GameOfLifeCell(false))
                )
        );

        gameOfLifeBoardTest.setBoard(testBoard);

        GameOfLifeColumn colTest = gameOfLifeBoardTest.getColumn(0);

        Assertions.assertEquals(colTest.countAliveCells(),1);
        Assertions.assertEquals(colTest.countDeadCells(),2);
    }

    @Test
    void equalsAndHashCodeAndToStringTest() {

        List<List<GameOfLifeCell>> testBoard = new ArrayList<>(
                Arrays.asList(
                        Arrays.asList(new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(true)),
                        Arrays.asList(new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(true)),
                        Arrays.asList(new GameOfLifeCell(true), new GameOfLifeCell(true), new GameOfLifeCell(false))
                )
        );
        gameOfLifeBoardTest.setBoard(testBoard);

        //colTest1 and colTest2 has same values of GameOfLifeCell objects, colTest3 is different
        GameOfLifeColumn colTest1 = gameOfLifeBoardTest.getColumn(0);
        GameOfLifeColumn colTest2 = gameOfLifeBoardTest.getColumn(1);
        GameOfLifeColumn colTest3 = gameOfLifeBoardTest.getColumn(2);

        //Equals tests
        Assertions.assertEquals(colTest1,colTest2);
        //Same objects
        Assertions.assertEquals(colTest1,colTest1);
        //Different values
        Assertions.assertNotEquals(colTest1,colTest3);
        //Object is null or object have different class
        Assertions.assertNotEquals(colTest1,new Object());
        Assertions.assertNotEquals(colTest1,null);

        //toString tests
        String resultTest = "GameOfLifeColumn [alive cells=1, dead cells=2]";
        Assertions.assertEquals(resultTest,colTest1.toString());

        //HashCode tests
        Assertions.assertEquals(colTest1.hashCode(),colTest2.hashCode());
    }
}