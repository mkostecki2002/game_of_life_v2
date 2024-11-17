package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class GameOfLifeRowTest {

    PlainGameOfLifeSimulator gameOfLifeSimulator = new PlainGameOfLifeSimulator();
    GameOfLifeBoard gameOfLifeBoardTest = new GameOfLifeBoard(3,3,gameOfLifeSimulator);

    @Test
    void countAliveAndDeadCells() {
        List<List<GameOfLifeCell>> testBoard = new ArrayList<>(
                Arrays.asList(
                        Arrays.asList(new GameOfLifeCell(false), new GameOfLifeCell(false),new GameOfLifeCell(true)),
                        Arrays.asList(new GameOfLifeCell(false), new GameOfLifeCell(false),new GameOfLifeCell(true)),
                        Arrays.asList(new GameOfLifeCell(true), new GameOfLifeCell(true),new GameOfLifeCell(false))
                )
        );

        gameOfLifeBoardTest.setBoard(testBoard);

        GameOfLifeRow rowTest = gameOfLifeBoardTest.getRow(2);

        Assertions.assertEquals(rowTest.countAliveCells(),2);
        Assertions.assertEquals(rowTest.countDeadCells(),1);
    }

    @Test
    void equalsAndHashCodeAndToStringTest() {
        List<List<GameOfLifeCell>> testBoard = new ArrayList<>(
                Arrays.asList(
                        Arrays.asList(new GameOfLifeCell(false), new GameOfLifeCell(false),new GameOfLifeCell(true)),
                        Arrays.asList(new GameOfLifeCell(false), new GameOfLifeCell(false),new GameOfLifeCell(true)),
                        Arrays.asList(new GameOfLifeCell(true), new GameOfLifeCell(true),new GameOfLifeCell(false))
                )
        );
        gameOfLifeBoardTest.setBoard(testBoard);

        //rowTest1 and rowTest2 has same values of GameOfLifeCell objects, rowTest3 is different
        GameOfLifeRow rowTest1 = gameOfLifeBoardTest.getRow(0);
        GameOfLifeRow rowTest2 = gameOfLifeBoardTest.getRow(1);
        GameOfLifeRow rowTest3 = gameOfLifeBoardTest.getRow(2);

        //Equals tests
        Assertions.assertEquals(rowTest1,rowTest2);
        //Same objects
        Assertions.assertEquals(rowTest1,rowTest1);
        //Diiferent values
        Assertions.assertNotEquals(rowTest1,rowTest3);

        //Object is null or object have different class
        Assertions.assertNotEquals(rowTest1,null);
        Assertions.assertNotEquals(rowTest1,new Object());

        //toString tests
        String resultTest = "GameOfLifeRow [alive cells=1, dead cells=2]";
        Assertions.assertEquals(resultTest,rowTest1.toString());

        //HashCode tests
        Assertions.assertEquals(rowTest1.hashCode(),rowTest2.hashCode());
    }
}