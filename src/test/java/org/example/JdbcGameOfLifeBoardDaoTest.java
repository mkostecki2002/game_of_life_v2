package org.example;

import org.junit.jupiter.api.Test;

import java.util.Locale;
import java.util.ResourceBundle;

import static org.junit.jupiter.api.Assertions.*;

class JdbcGameOfLifeBoardDaoTest {
    GameOfLifeBoardDaoFactory daoFactory = new GameOfLifeBoardDaoFactory();
    FileGameOfLifeBoardDao dao1 = daoFactory.getFileGameOfLifeBoardDao("src/test/resources/GameOfLifeBoardTest1.dat");
    JdbcGameOfLifeBoardDao dao2 = daoFactory.getJdbcGameOfLifeBoardDao("jdbc:h2:~/testdb","","");
    GameOfLifeBoard golb = dao1.read();

    JdbcGameOfLifeBoardDaoTest() throws GameOfLifeFileException {
    }

    @Test
    void getConnection() throws GameOfLifeDatabaseException {
        dao2.write(golb);

        GameOfLifeBoard readBoard = dao2.read();
        assertEquals(golb, readBoard);
        assertNotSame(golb, readBoard);

    }

}