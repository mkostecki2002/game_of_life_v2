package org.example;

import org.apache.commons.lang3.ObjectUtils;

import java.sql.*;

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
    public void write(GameOfLifeBoard obj) throws GameOfLifeDatabaseException {
        String queryBoard = "INSERT INTO GAME_OF_LIFE_BOARDS(WIDTH,HEIGHT,DENSITY) VALUES(?,?,?)";
        String queryBoardValues = "INSERT INTO GAME_OF_LIFE_VALUES_OF_BOARD(ROWINDEX,COLUMNINDEX,ISALIVE,ID_GAME_OF_LIFE_BOARD) " +
                "VALUES(?,?,?,?)";
        try (Connection connection = this.getConnection();
             PreparedStatement statement1 = connection.prepareStatement(queryBoard);
             PreparedStatement statement2 = connection.prepareStatement(queryBoardValues)) {
            statement1.setInt(1, obj.getWidth());
            statement1.setInt(2, obj.getHeight());
            statement1.setDouble(3, obj.getDensity());
            statement1.executeUpdate();

//            for (int i = 0; i < obj.getHeight(); i++) {
//                for (int j = 0; j < obj.getWidth(); j++) {
//                    statement2.setInt(1, i);
//                    statement2.setInt(2, j);
//                    statement2.setBoolean(3, obj.get(i,j));
//                }
//            }


        } catch (SQLException e) {
            throw new GameOfLifeDatabaseException("some.bundle",e);
        }
    }

    @Override
    public GameOfLifeBoard read() throws GameOfLifeFileException {
        return null;
    }

    @Override
    public void close(){

    }
}
