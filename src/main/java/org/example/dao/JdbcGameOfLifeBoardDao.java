package org.example.dao;

import org.example.data.GameOfLifeBoard;
import org.example.data.PlainGameOfLifeSimulator;
import org.example.exceptions.GameOfLifeDatabaseException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;

public class JdbcGameOfLifeBoardDao implements Dao<GameOfLifeBoard> {

    String url;
    String username;
    String password;
    String boardName = "gameOfLifeBoard";

    private static final Logger logger = LoggerFactory.getLogger(JdbcGameOfLifeBoardDao.class);

    public JdbcGameOfLifeBoardDao(String url, String username, String password, String boardName) {
        this.url = url;
        this.username = username;
        this.password = password;
        this.boardName = boardName;
    }

    public JdbcGameOfLifeBoardDao(String url, String username, String password) {
        this.url = url;
        this.username = username;
        this.password = password;
    }

    public Connection getConnection() throws GameOfLifeDatabaseException {
        try {
            return DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            throw new GameOfLifeDatabaseException("databaseError.connection",e);
        }
    }

    @Override
    public void write(GameOfLifeBoard obj) throws GameOfLifeDatabaseException {
        String queryCheckBoard = "SELECT COUNT(*) AS COUNT FROM GAME_OF_LIFE_BOARDS WHERE NAME = ?";
        String queryBoard = "INSERT INTO GAME_OF_LIFE_BOARDS(NAME,WIDTH,HEIGHT,DENSITY)"
                + " VALUES(?,?,?,?)";
        String queryBoardValues = "INSERT INTO GAME_OF_LIFE_VALUES_OF_BOARD(ROWINDEX,COLUMNINDEX,"
                + "ISALIVE,ID_GAME_OF_LIFE_BOARD) VALUES(?,?,?,?)";
        try (Connection connection = this.getConnection();
             PreparedStatement checkStatement = connection.prepareStatement(queryCheckBoard);
             PreparedStatement statement1 = connection.prepareStatement(queryBoard, Statement.RETURN_GENERATED_KEYS);
             PreparedStatement statement2 = connection.prepareStatement(queryBoardValues)) {

            // Setting name for board
            obj.setName(boardName);

            checkStatement.setString(1, boardName);
            try (ResultSet resultSet = checkStatement.executeQuery()) {
                if (resultSet.next()) {
                    if (resultSet.getInt("COUNT") > 0) {
                        throw new GameOfLifeDatabaseException("databaseError.repeatedValue");
                    }
                }
            }catch(SQLException exception) {
                throw new GameOfLifeDatabaseException("databaseError", exception);
            }

            if (boardName.isEmpty()) {
                throw new GameOfLifeDatabaseException("databaseError");
            }

            statement1.setString(1, obj.getName());
            statement1.setInt(2, obj.getWidth());
            statement1.setInt(3, obj.getHeight());
            statement1.setInt(4, obj.getDensity());
            statement1.executeUpdate();

            ResultSet generatedKeys = statement1.getGeneratedKeys();
            if (!generatedKeys.next()) {
                logger.error("Couldn't get generated key");
                throw new GameOfLifeDatabaseException("databaseError.couldntGenerateKey");
            }
            
            // Pobieramy ID planszy raz, przed wejściem do pętli
            int boardId = generatedKeys.getInt(1);
            
            for (int i = 0; i < obj.getHeight(); i++) {
                for (int j = 0; j < obj.getWidth(); j++) {
                    statement2.setInt(1, i);
                    statement2.setInt(2, j);
                    statement2.setBoolean(3, obj.get(j, i));
                    statement2.setInt(4, boardId);
                    statement2.addBatch();
                }
                statement2.executeBatch();
            }


        } catch (SQLException e) {
            throw new GameOfLifeDatabaseException("databaseError",e);
        }
    }

    @Override
    public GameOfLifeBoard read() throws GameOfLifeDatabaseException {
        String selectQueryBoard = "SELECT * FROM GAME_OF_LIFE_BOARDS WHERE NAME = ?";
        // Poprawka: JOIN powinien łączyć po kluczu obcym (ID_GAME_OF_LIFE_BOARD), a nie po ID komórki (gv.ID)
        String selectQueryValues = "SELECT gv.* FROM GAME_OF_LIFE_VALUES_OF_BOARD gv "
                + "JOIN GAME_OF_LIFE_BOARDS g ON gv.ID_GAME_OF_LIFE_BOARD = g.ID WHERE g.NAME = ?";
        try (Connection connection = this.getConnection();
             PreparedStatement statement1 = connection.prepareStatement(
                     selectQueryBoard);
             PreparedStatement statement2 = connection.prepareStatement(
                     selectQueryValues)) {

            statement1.setString(1, boardName);
            statement2.setString(1, boardName);
            boolean boardExist = false;
            int width = 0;
            int height = 0;
            int density = 0;

            try (ResultSet resultSetBoards = statement1.executeQuery()) {
                if (resultSetBoards.next()) {
                    boardExist = true;
                    width = resultSetBoards.getInt("WIDTH");
                    height = resultSetBoards.getInt("HEIGHT");
                    density = resultSetBoards.getInt("DENSITY");
                }
            }

            if (!boardExist) {
                throw new GameOfLifeDatabaseException("databaseError.emptyValue");
            }

            GameOfLifeBoard board = new GameOfLifeBoard(width, height, density, new PlainGameOfLifeSimulator());
            logger.info("Board dimensions: width={}, height={}, density={}", width, height, density);

            try (ResultSet resultSetValues = statement2.executeQuery()) {
                while (resultSetValues.next()) {
                    int rowIndex = resultSetValues.getInt("ROWINDEX");
                    int columnIndex = resultSetValues.getInt("COLUMNINDEX");
                    boolean isAlive = resultSetValues.getBoolean("ISALIVE");
                    board.set(columnIndex, rowIndex, isAlive);
                }
            }
            return board;

        } catch (SQLException e) {
            throw new GameOfLifeDatabaseException("databaseError",e);
        }
    }

    public void delete(String name) throws GameOfLifeDatabaseException {
        String queryDeleteValues = "DELETE FROM GAME_OF_LIFE_VALUES_OF_BOARD WHERE ID_GAME_OF_LIFE_BOARD IN (SELECT ID FROM GAME_OF_LIFE_BOARDS WHERE NAME = ?)";
        String queryDeleteBoard = "DELETE FROM GAME_OF_LIFE_BOARDS WHERE NAME = ?";

        try (Connection connection = this.getConnection()) {
            boolean originalAutoCommit = connection.getAutoCommit();
            connection.setAutoCommit(false);

            try (PreparedStatement deleteValuesStmt = connection.prepareStatement(queryDeleteValues);
                 PreparedStatement deleteBoardStmt = connection.prepareStatement(queryDeleteBoard)) {

                deleteValuesStmt.setString(1, name);
                deleteValuesStmt.executeUpdate();

                deleteBoardStmt.setString(1, name);
                deleteBoardStmt.executeUpdate();

                connection.commit();
            } catch (SQLException e) {
                connection.rollback();
                throw e;
            } finally {
                connection.setAutoCommit(originalAutoCommit);
            }
        } catch (SQLException e) {
            throw new GameOfLifeDatabaseException("databaseError", e);
        }
    }

    @Override
    public void close(){

    }
}
