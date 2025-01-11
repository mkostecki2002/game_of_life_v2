package org.example;

import org.apache.commons.lang3.ObjectUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;

public class JdbcGameOfLifeBoardDao implements Dao<GameOfLifeBoard>{

    String url;
    String username;
    String password;
    private static final Logger logger = LoggerFactory.getLogger(JdbcGameOfLifeBoardDao.class);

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

            for (int i = 0; i < obj.getHeight(); i++) {
                for (int j = 0; j < obj.getWidth(); j++) {
                    statement2.setInt(1, i);
                    statement2.setInt(2, j);
                    statement2.setBoolean(3, obj.get(i,j));
                    statement2.setInt(4, j+1);
                }
            }


        } catch (SQLException e) {
            throw new GameOfLifeDatabaseException("some.bundle",e);
        }
    }
    //Nie wiem jeszcze co dokladnie powinno return'owac i nie testowalem tego
    @Override
    public GameOfLifeBoard read() throws GameOfLifeDatabaseException {
        var selectQueryBoard = "SELECT * FROM GAME_OF_LIFE_BOARDS";
        var selectQueryValues = "SELECT * FROM GAME_OF_LIFE_VALUES_OF_BOARD";
        try (Connection connection = this.getConnection();
             Statement statement1 = connection.createStatement();
             Statement statement2 = connection.createStatement()) {
            ResultSet resultSetBoard = statement1.executeQuery(selectQueryBoard);
            ResultSet resultSetValue = statement2.executeQuery(selectQueryValues);
            while (resultSetBoard.next()) {
                logger.info("WIDTH: {}, HEIGHT {}, DENSITY {}", resultSetBoard.getString("WIDTH"), resultSetBoard.getString("HEIGHT"), resultSetValue.getString("DENSITY"));
            }
            while (resultSetValue.next()) { // Zalezy jako co sie zrobi ID to trzeba zmienic get
                logger.info("ROWINDEX {}, COLUMNINDEX {}, ISALIVE {}, ID_GAME_OF_LIFE_BOARD {}", resultSetValue.getInt("ROWINDEX"), resultSetValue.getInt("COLUMNINDEX"), resultSetValue.getBoolean("ISALIVE"), resultSetValue.getString("ID_GAME_OF_LIFE_BOARD"));
            }
        } catch (SQLException e) {
            throw new GameOfLifeDatabaseException("some.bundle",e);
        }
    }

    @Override
    public void close(){

    }
}
