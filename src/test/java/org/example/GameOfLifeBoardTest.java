package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

class GameOfLifeBoardTest {
    PlainGameOfLifeSimulator gameOfLifeSimulator = new PlainGameOfLifeSimulator();
    GameOfLifeBoard gameOfLifeBoardTest = new GameOfLifeBoard(5,5,gameOfLifeSimulator);
    GameOfLifeBoard gameOfLifeBoardTest1 = new GameOfLifeBoard(4,5,gameOfLifeSimulator);

    @Test
    void GameOfLifeBoardConstructorTest(){
        PlainGameOfLifeSimulator sim = new PlainGameOfLifeSimulator();
        GameOfLifeBoard golbTest1 = new GameOfLifeBoard(4,4, sim);
        GameOfLifeBoard golbTest2 = new GameOfLifeBoard(4,4, sim);

        GameOfLifeCell [][] golbTest1Board = golbTest1.getBoard();
        GameOfLifeCell [][] golbTest2Board = golbTest2.getBoard();

        int counter = 0;

        for (int i = 0; i < 4; i++){
            for (int j = 0; j < 4; j++){
                if (golbTest1Board[i][j].getCellValue() != golbTest2Board[i][j].getCellValue()){
                    counter++;
                }
            }
        }
        Assertions.assertTrue(counter > 0);
    }

    /**
     * testBoard values of GameOfLifeCell objects
     * [true,false,false,false,true]
     * [false,false,false,true,true]
     * [true,false,true,true,true]
     * [false,false,false,false,true]
     * [true,true,false,false,true]
     */
    @Test
    void doSimulationStepTest() {
        GameOfLifeCell [][] testBoard = {
                {new GameOfLifeCell(true),
                        new GameOfLifeCell(false),
                        new GameOfLifeCell(false),
                        new GameOfLifeCell(false),
                        new GameOfLifeCell(true)},
                {new GameOfLifeCell(false),
                        new GameOfLifeCell(false),
                        new GameOfLifeCell(false),
                        new GameOfLifeCell(true),
                        new GameOfLifeCell(true)},
                {new GameOfLifeCell(true),
                        new GameOfLifeCell(false),
                        new GameOfLifeCell(true),
                        new GameOfLifeCell(false),
                        new GameOfLifeCell(false)},
                {new GameOfLifeCell(false),
                        new GameOfLifeCell(false),
                        new GameOfLifeCell(false),
                        new GameOfLifeCell(false),
                        new GameOfLifeCell(true)},
                {new GameOfLifeCell(true),
                        new GameOfLifeCell(true),
                        new GameOfLifeCell(false),
                        new GameOfLifeCell(false),
                        new GameOfLifeCell(true)},
        };

        gameOfLifeBoardTest.setBoard(testBoard);

        gameOfLifeBoardTest.doSimulationStep();
        GameOfLifeCell [][] testBoard2 = gameOfLifeBoardTest.getBoard();

        Assertions.assertTrue(testBoard2[2][0].getCellValue());
        Assertions.assertTrue(testBoard2[1][1].getCellValue());

        Assertions.assertFalse(testBoard2[4][4].getCellValue());
        Assertions.assertFalse(testBoard2[2][2].getCellValue());

        Assertions.assertFalse(testBoard2[2][1].getCellValue());
    }

    @Test
    void getterAndSetterTest(){
        gameOfLifeBoardTest.set(0,0,true);
        Assertions.assertTrue(gameOfLifeBoardTest.get(0,0));
        gameOfLifeBoardTest.set(0,0,false);
        Assertions.assertFalse(gameOfLifeBoardTest.get(0,0));
    }

}