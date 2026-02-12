package org.example.dao;

public class GameOfLifeBoardDaoFactory {
    public FileGameOfLifeBoardDao getFileGameOfLifeBoardDao(String fileName) {
        return new FileGameOfLifeBoardDao(fileName);
    }

    public JdbcGameOfLifeBoardDao getJdbcGameOfLifeBoardDaoWithBoardName(String url, String username, String password,
                                                            String boardName) {
        return new JdbcGameOfLifeBoardDao(url, username, password, boardName);
    }

    public JdbcGameOfLifeBoardDao getJdbcGameOfLifeBoardDao(String url, String username, String password) {
        return new JdbcGameOfLifeBoardDao(url, username, password);
    }
}
