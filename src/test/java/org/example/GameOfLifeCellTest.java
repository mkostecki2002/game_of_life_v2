package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

class GameOfLifeCellTest {

    PlainGameOfLifeSimulator gameOfLifeSimulator = new PlainGameOfLifeSimulator();
    GameOfLifeBoard gameOfLifeBoardTest = new GameOfLifeBoard(2,2,gameOfLifeSimulator);
    ArrayList<GameOfLifeColumn> columns = new ArrayList<>();
    ArrayList<GameOfLifeRow> rows = new ArrayList<>();

    @Test
    void getterTestGameOfLifeCell() {
        for (int i = 0; i < 2; i++){
            rows.add(new GameOfLifeRow(i));
            for (int j = 0; j < 2; j++){
                if (i == 0) {
                    columns.add(new GameOfLifeColumn(j));
                }
            }
        }

        GameOfLifeCell [][] testBoard = {
                {new GameOfLifeCell(false,gameOfLifeBoardTest,rows.get(0),columns.get(0)),
                        new GameOfLifeCell(false,gameOfLifeBoardTest,rows.get(0),columns.get(1))},
                {new GameOfLifeCell(false, gameOfLifeBoardTest, rows.get(1), columns.get(0)),
                        new GameOfLifeCell(false, gameOfLifeBoardTest, rows.get(1), columns.get(1))}

        };
        gameOfLifeBoardTest.setBoard(testBoard);

        GameOfLifeCell cell = gameOfLifeBoardTest.getCell(0,0);
        cell.updateState(true);
        Assertions.assertTrue(cell.getCellValue());
    }
}