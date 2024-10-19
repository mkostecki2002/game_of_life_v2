package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameOfLifeBoardTest {

    @Test
    void GameOfLifeBoardConstructorTest(){
        GameOfLifeBoard golbTest1 = new GameOfLifeBoard(4,4);
        GameOfLifeBoard golbTest2 = new GameOfLifeBoard(4,4);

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
    void doStepTest() {
        GameOfLifeBoard gameOfLifeBoardTest = new GameOfLifeBoard(5,5);
        boolean [][] testBoard = {
                {true,false,false,false,true},
                {false,false,false,true,true},
                {true,false,true,false,false},
                {false,false,false,false,true},
                {true,true,false,false,true},
        };
        gameOfLifeBoardTest.setBoard(testBoard);
        gameOfLifeBoardTest.doStep();

        Assertions.assertTrue(gameOfLifeBoardTest.getBoard()[2][0]);
        Assertions.assertTrue(gameOfLifeBoardTest.getBoard()[1][1]);

        Assertions.assertFalse(gameOfLifeBoardTest.getBoard()[4][4]);
        Assertions.assertFalse(gameOfLifeBoardTest.getBoard()[2][2]);
    }
}