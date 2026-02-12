package org.example;

import org.example.dao.FileGameOfLifeBoardDao;
import org.example.dao.GameOfLifeBoardDaoFactory;
import org.example.dao.JdbcGameOfLifeBoardDao;
import org.example.data.GameOfLifeBoard;
import org.example.exceptions.GameOfLifeDatabaseException;
import org.example.exceptions.GameOfLifeFileException;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

class JdbcGameOfLifeBoardDaoTest {
    GameOfLifeBoardDaoFactory daoFactory = new GameOfLifeBoardDaoFactory();
    FileGameOfLifeBoardDao dao1 = daoFactory.getFileGameOfLifeBoardDao("src/test/resources/GameOfLifeBoardTest1.dat");
    JdbcGameOfLifeBoardDao dao2 = daoFactory.getJdbcGameOfLifeBoardDaoWithBoardName("jdbc:h2:~/testdb","","", "test");
    GameOfLifeBoard golb = dao1.read();

    JdbcGameOfLifeBoardDaoTest() throws GameOfLifeFileException {
    }

    @Test
    void getConnection() throws GameOfLifeDatabaseException {
        dao2.delete("test");
        dao2.write(golb);
        GameOfLifeBoard readBoard = dao2.read();
        assertEquals(golb, readBoard);
        assertNotSame(golb, readBoard);
        dao2.delete("test");
    }

    @Test
    void writeWithoutCommit() throws GameOfLifeDatabaseException {
        Connection connection = dao2.getConnection();
        try {
            connection.setAutoCommit(false);
            dao2.write(golb);
            connection.rollback();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Test
    void writeWithInvalidConnection() {
        JdbcGameOfLifeBoardDao dao = daoFactory.getJdbcGameOfLifeBoardDao("jdbc:invalid", "", "");
        assertThrows(GameOfLifeDatabaseException.class, () -> dao.write(golb));
    }
}



