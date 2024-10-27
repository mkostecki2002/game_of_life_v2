package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class GameOfLifeBoardTest {

    @Test
    void GameOfLifeBoardConstructorTest(){
        PlainGameOfLifeSimulator sim = new PlainGameOfLifeSimulator();
        GameOfLifeBoard golbTest1 = new GameOfLifeBoard(4,4, sim);
        GameOfLifeBoard golbTest2 = new GameOfLifeBoard(4,4, sim);

        boolean [][] golbTest1Board = golbTest1.getBoard();
        boolean [][] golbTest2Board = golbTest2.getBoard();

        int counter = 0;

        for (int i = 0; i < 4; i++){
            for (int j = 0; j < 4; j++){
                if (golbTest1Board[i][j] != golbTest2Board[i][j]){
                    counter++;
                }
            }
        }
        Assertions.assertTrue(counter > 0);
    }

    @Test
    void doSimulationStepTest() {
        PlainGameOfLifeSimulator sim = new PlainGameOfLifeSimulator();
        GameOfLifeBoard gameOfLifeBoardTest = new GameOfLifeBoard(5,5, sim);
        boolean [][] testBoard = {
                {true,false,false,false,true},
                {false,false,false,true,true},
                {true,false,true,false,false},
                {false,false,false,false,true},
                {true,true,false,false,true},
        };
        gameOfLifeBoardTest.setBoard(testBoard);
        gameOfLifeBoardTest.doSimulationStep();
        boolean [][] testBoard2 = gameOfLifeBoardTest.getBoard();

        Assertions.assertTrue(testBoard2[2][0]);
        Assertions.assertTrue(testBoard2[1][1]);

        Assertions.assertFalse(testBoard2[4][4]);
        Assertions.assertFalse(testBoard2[2][2]);

        Assertions.assertFalse(testBoard2[2][1]);
    }

    @Test
    void GetterAndSetterTest(){
        PlainGameOfLifeSimulator sim = new PlainGameOfLifeSimulator();
        GameOfLifeBoard gameOfLifeBoardTest = new GameOfLifeBoard(2,2, sim);
        boolean [][] testBoard = {
                {false,false},
                {false,false},
        };
        gameOfLifeBoardTest.setBoard(testBoard);
        gameOfLifeBoardTest.get(0,0);
        Assertions.assertFalse(gameOfLifeBoardTest.get(0,0));
        gameOfLifeBoardTest.set(0,0,true);
        Assertions.assertTrue(gameOfLifeBoardTest.get(0,0));
    }
}