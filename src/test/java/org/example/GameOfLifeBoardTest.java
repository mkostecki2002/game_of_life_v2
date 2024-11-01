package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

class GameOfLifeBoardTest {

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

    @Test
    void doSimulationStepTest() {
        PlainGameOfLifeSimulator sim = new PlainGameOfLifeSimulator();
        GameOfLifeBoard gameOfLifeBoardTest = new GameOfLifeBoard(5,5, sim);
        ArrayList<GameOfLifeColumn> columns = new ArrayList<>();
        ArrayList<GameOfLifeRow> rows = new ArrayList<>();

        for (int i = 0; i < 5; i++){
            rows.add(new GameOfLifeRow(i, gameOfLifeBoardTest));
            for (int j = 0; j < 5; j++){
                if (i == 0) {
                    columns.add(new GameOfLifeColumn(j, gameOfLifeBoardTest));
                }
            }
        }

        GameOfLifeCell [][] testBoard = {
                {new GameOfLifeCell(true,gameOfLifeBoardTest,rows.get(0),columns.get(0)),
                        new GameOfLifeCell(false,gameOfLifeBoardTest,rows.get(0),columns.get(1)),
                        new GameOfLifeCell(false,gameOfLifeBoardTest,rows.get(0),columns.get(2)),
                        new GameOfLifeCell(false,gameOfLifeBoardTest,rows.get(0),columns.get(3)),
                        new GameOfLifeCell(true,gameOfLifeBoardTest,rows.get(0),columns.get(4))},
                {new GameOfLifeCell(false,gameOfLifeBoardTest,rows.get(1),columns.get(0)),
                        new GameOfLifeCell(false,gameOfLifeBoardTest,rows.get(1),columns.get(1)),
                        new GameOfLifeCell(false,gameOfLifeBoardTest,rows.get(1),columns.get(2)),
                        new GameOfLifeCell(true,gameOfLifeBoardTest,rows.get(1),columns.get(3)),
                        new GameOfLifeCell(true,gameOfLifeBoardTest,rows.get(1),columns.get(4))},
                {new GameOfLifeCell(true,gameOfLifeBoardTest,rows.get(2),columns.get(0)),
                        new GameOfLifeCell(false,gameOfLifeBoardTest,rows.get(2),columns.get(1)),
                        new GameOfLifeCell(true,gameOfLifeBoardTest,rows.get(2),columns.get(2)),
                        new GameOfLifeCell(false,gameOfLifeBoardTest,rows.get(2),columns.get(3)),
                        new GameOfLifeCell(false,gameOfLifeBoardTest,rows.get(2),columns.get(4))},
                {new GameOfLifeCell(false,gameOfLifeBoardTest,rows.get(3),columns.get(0)),
                        new GameOfLifeCell(false,gameOfLifeBoardTest,rows.get(3),columns.get(1)),
                        new GameOfLifeCell(false,gameOfLifeBoardTest,rows.get(3),columns.get(2)),
                        new GameOfLifeCell(false,gameOfLifeBoardTest,rows.get(3),columns.get(3)),
                        new GameOfLifeCell(true,gameOfLifeBoardTest,rows.get(3),columns.get(4))},
                {new GameOfLifeCell(true,gameOfLifeBoardTest,rows.get(4),columns.get(0)),
                        new GameOfLifeCell(true,gameOfLifeBoardTest,rows.get(4),columns.get(1)),
                        new GameOfLifeCell(false,gameOfLifeBoardTest,rows.get(4),columns.get(2)),
                        new GameOfLifeCell(false,gameOfLifeBoardTest,rows.get(4),columns.get(3)),
                        new GameOfLifeCell(true,gameOfLifeBoardTest,rows.get(4),columns.get(4))},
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
    void GetterAndSetterTest(){
        PlainGameOfLifeSimulator sim = new PlainGameOfLifeSimulator();
        GameOfLifeBoard gameOfLifeBoardTest = new GameOfLifeBoard(2,2, sim);
        ArrayList<GameOfLifeColumn> columns = new ArrayList<>();
        ArrayList<GameOfLifeRow> rows = new ArrayList<>();

        for (int i = 0; i < 2; i++){
            rows.add(new GameOfLifeRow(i, gameOfLifeBoardTest));
            for (int j = 0; j < 2; j++){
                if (i == 0) {
                    columns.add(new GameOfLifeColumn(j, gameOfLifeBoardTest));
                }
            }
        }

        GameOfLifeCell [][] testBoard = {
                {new GameOfLifeCell(false,gameOfLifeBoardTest,rows.get(0),columns.get(0)),
                        new GameOfLifeCell(false,gameOfLifeBoardTest,rows.get(0),columns.get(1))},
                {new GameOfLifeCell(false,gameOfLifeBoardTest,rows.get(1),columns.get(0)),
                        new GameOfLifeCell(false,gameOfLifeBoardTest,rows.get(1),columns.get(1))},
        };
        gameOfLifeBoardTest.setBoard(testBoard);
        gameOfLifeBoardTest.get(0,0);
        Assertions.assertFalse(gameOfLifeBoardTest.get(0,0));
        gameOfLifeBoardTest.set(0,0,true);
        Assertions.assertTrue(gameOfLifeBoardTest.get(0,0));
    }
}