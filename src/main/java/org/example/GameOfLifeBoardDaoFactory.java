package org.example;

public class GameOfLifeBoardDaoFactory {
    FileGameOfLifeBoardDao getFileGameOfLifeBoardDao(String fileName) {
        return new FileGameOfLifeBoardDao(fileName);
    }
}
