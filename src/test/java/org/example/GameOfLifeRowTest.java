package org.example;

import org.example.dao.FileGameOfLifeBoardDao;
import org.example.dao.GameOfLifeBoardDaoFactory;
import org.example.data.GameOfLifeBoard;
import org.example.data.GameOfLifeCell;
import org.example.data.GameOfLifeRow;
import org.example.exceptions.GameOfLifeFileException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class GameOfLifeRowTest {
    GameOfLifeBoardDaoFactory daoFactory = new GameOfLifeBoardDaoFactory();
    FileGameOfLifeBoardDao dao = daoFactory.getFileGameOfLifeBoardDao("src/test/resources/GameOfLifeRowAndColumnTest1.dat");
    GameOfLifeBoard golb = dao.read();

    GameOfLifeRowTest() throws GameOfLifeFileException {
    }

    /**
     * Values of GameOfLifeCell objects of board golb
     * [false,false,true]
     * [false,false,true]
     * [true,true,false]
     * **/
    @Test
    void countAliveAndDeadCells() {
        GameOfLifeRow rowTest = golb.getRow(2);

        Assertions.assertEquals(2, rowTest.countAliveCells());
        Assertions.assertEquals(1, rowTest.countDeadCells());
    }

    @Test
    void equalsAndHashCodeAndToStringTest() {
        //rowTest1 and rowTest2 has same values of GameOfLifeCell objects, rowTest3 is different
        GameOfLifeRow rowTest1 = golb.getRow(0);
        GameOfLifeRow rowTest2 = golb.getRow(1);
        GameOfLifeRow rowTest3 = golb.getRow(2);

        //Equals tests
        Assertions.assertEquals(rowTest1,rowTest2);
        //Same objects
        Assertions.assertEquals(rowTest1,rowTest1);
        //Diiferent values
        Assertions.assertNotEquals(rowTest1,rowTest3);

        //Object is null or object have different class
        Assertions.assertNotEquals(null, rowTest1);
        Assertions.assertNotEquals(new Object(), rowTest1);

        //toString tests
        String resultTest = "GameOfLifeRow [alive cells=1, dead cells=2]";
        Assertions.assertEquals(resultTest,rowTest1.toString());

        //HashCode tests
        Assertions.assertEquals(rowTest1.hashCode(),rowTest2.hashCode());
    }

    @Test
    void cloneTest() {
        GameOfLifeRow original = golb.getRow(1);
        GameOfLifeRow cloned = original.clone();

        Assertions.assertNotSame(original, cloned);
        Assertions.assertNotSame(original.row(), cloned.row());
        Assertions.assertEquals(original, cloned);

        for (int i = 0; i < original.row().size(); i++) {
            GameOfLifeCell originalCell = original.row().get(i);
            GameOfLifeCell clonedCell = cloned.row().get(i);

            Assertions.assertNotSame(originalCell, clonedCell);
            Assertions.assertEquals(originalCell, clonedCell);
        }
    }
}