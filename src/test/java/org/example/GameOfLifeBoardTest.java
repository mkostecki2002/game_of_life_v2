package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class GameOfLifeBoardTest {
    PlainGameOfLifeSimulator gameOfLifeSimulator = new PlainGameOfLifeSimulator();
    GameOfLifeBoard gameOfLifeBoardTest = new GameOfLifeBoard(5,5,gameOfLifeSimulator);

    @Test
    void GameOfLifeBoardConstructorTest(){
        PlainGameOfLifeSimulator sim = new PlainGameOfLifeSimulator();
        GameOfLifeBoard golbTest1 = new GameOfLifeBoard(4,4, sim);
        GameOfLifeBoard golbTest2 = new GameOfLifeBoard(4,4, sim);

        List<List<GameOfLifeCell>> golbTest1Board = golbTest1.getBoard();
        List<List<GameOfLifeCell>> golbTest2Board = golbTest2.getBoard();

        int counter = 0;

        for (int i = 0; i < 4; i++){
            for (int j = 0; j < 4; j++){
                if (golbTest1Board.get(i).get(j).getCellValue() != golbTest2Board.get(i).get(j).getCellValue()){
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
        List<List<GameOfLifeCell>> testBoard =
                new ArrayList<>(Arrays.asList(
                        Arrays.asList(new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(true)),
                        Arrays.asList(new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(true), new GameOfLifeCell(true)),
                        Arrays.asList(new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(false)),
                        Arrays.asList(new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(true)),
                        Arrays.asList(new GameOfLifeCell(true), new GameOfLifeCell(true), new GameOfLifeCell(false), new GameOfLifeCell(false), new GameOfLifeCell(true))
                ));

        gameOfLifeBoardTest.setBoard(testBoard);

        //It shouldn't change anything
        gameOfLifeBoardTest.setBoard(null);

        gameOfLifeBoardTest.doSimulationStep();
        List<List<GameOfLifeCell>> testBoard2 = gameOfLifeBoardTest.getBoard();

        Assertions.assertTrue(testBoard2.get(2).get(0).getCellValue());
        Assertions.assertTrue(testBoard2.get(1).get(1).getCellValue());

        Assertions.assertFalse(testBoard2.get(4).get(4).getCellValue());
        Assertions.assertFalse(testBoard2.get(2).get(2).getCellValue());

        Assertions.assertFalse(testBoard2.get(2).get(1).getCellValue());
    }

    @Test
    void getterAndSetterTest(){
        gameOfLifeBoardTest.set(0,0,true);
        Assertions.assertTrue(gameOfLifeBoardTest.get(0,0));
        gameOfLifeBoardTest.set(0,0,false);
        Assertions.assertFalse(gameOfLifeBoardTest.get(0,0));
    }

    @Test
    void equalsAndHashCodeAndToStringTest(){
        List<List<GameOfLifeCell>> testBoard1 =
                new ArrayList<>(Arrays.asList(
                        Arrays.asList(new GameOfLifeCell(true), new GameOfLifeCell(false)),
                        Arrays.asList(new GameOfLifeCell(false), new GameOfLifeCell(false))
                ));
        List<List<GameOfLifeCell>> testBoard2 =
                new ArrayList<>(Arrays.asList(
                        Arrays.asList(new GameOfLifeCell(true), new GameOfLifeCell(false)),
                        Arrays.asList(new GameOfLifeCell(false), new GameOfLifeCell(false))
                ));

        List<List<GameOfLifeCell>> testBoard3 =
                new ArrayList<>(Arrays.asList(
                        Arrays.asList(new GameOfLifeCell(false), new GameOfLifeCell(false)),
                        Arrays.asList(new GameOfLifeCell(false), new GameOfLifeCell(false))
                ));
        GameOfLifeBoard golb1 = new GameOfLifeBoard(2,2,gameOfLifeSimulator);
        GameOfLifeBoard golb2 = new GameOfLifeBoard(2,2,gameOfLifeSimulator);
        golb1.setBoard(testBoard1);
        golb2.setBoard(testBoard2);

        //Equals same values
        Assertions.assertEquals(golb1, golb2);

        //Equals itself
        Assertions.assertEquals(golb1, golb1);

        golb1.setBoard(testBoard3);
        Assertions.assertNotEquals(golb2, golb1);

        //Object is null
        Assertions.assertNotEquals(golb2, null);

        //Object has different class
        Assertions.assertNotEquals(golb2, new Object());

        String resultToString = "GameOfLifeBoard [board=[GameOfLifeCell [value=false],GameOfLifeCell [value=false]]," +
                "[GameOfLifeCell [value=false],GameOfLifeCell [value=false]]]";
        Assertions.assertEquals(golb1.toString(), resultToString);


        //HashCode test
        Assertions.assertNotEquals(golb1.hashCode(), golb2.hashCode());
       }
}