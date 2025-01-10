package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcGameOfLifeBoardDao implements Dao<GameOfLifeBoard>{

    String url;
    String username;
    String password;

    public JdbcGameOfLifeBoardDao(String url, String username, String password) {
        this.url = url;
        this.username = username;
        this.password = password;
    }

    public Connection getConnection() throws GameOfLifeDatabaseException {
        try {
            return DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            throw new GameOfLifeDatabaseException("some.bundle",e);
        }
    }

    @Override
    public void write(GameOfLifeBoard obj) throws GameOfLifeFileException {

    }

    @Override
    public GameOfLifeBoard read() throws GameOfLifeFileException {
        return null;
    }

    @Override
    public void close(){

    }
}
