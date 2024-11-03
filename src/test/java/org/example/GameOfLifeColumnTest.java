package org.example;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class GameOfLifeColumnTest {

    PlainGameOfLifeSimulator gameOfLifeSimulator = new PlainGameOfLifeSimulator();
    GameOfLifeBoard gameOfLifeBoardTest = new GameOfLifeBoard(2,3,gameOfLifeSimulator);
    ArrayList<GameOfLifeColumn> columns = new ArrayList<>();
    ArrayList<GameOfLifeRow> rows = new ArrayList<>();

    @Test
    void countAliveCellsandDeadCells() {

        for (int i = 0; i < 3; i++){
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
                        new GameOfLifeCell(false, gameOfLifeBoardTest, rows.get(1), columns.get(1))},
                {new GameOfLifeCell(false, gameOfLifeBoardTest, rows.get(2), columns.get(0)),
                        new GameOfLifeCell(false, gameOfLifeBoardTest, rows.get(2), columns.get(1))}
        };

        gameOfLifeBoardTest.setBoard(testBoard);

        GameOfLifeColumn column = columns.getFirst();
        ArrayList<GameOfLifeCell> listOfColumn = column.getColumn();
        for (int i = 0; i < listOfColumn.size(); i++) {
            if (i == 1) {
                listOfColumn.get(i).updateState(false);
                continue;
            }
             listOfColumn.get(i).updateState(true);
        }
        assertEquals(column.countAliveCells(), (listOfColumn.size()-1));
        assertEquals(column.countDeadCells(), 1);
    }
}