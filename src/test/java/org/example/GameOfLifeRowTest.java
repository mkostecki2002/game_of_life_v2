package org.example;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class GameOfLifeRowTest {

    PlainGameOfLifeSimulator gameOfLifeSimulator = new PlainGameOfLifeSimulator();
    GameOfLifeBoard gameOfLifeBoardTest = new GameOfLifeBoard(3,2,gameOfLifeSimulator);
    ArrayList<GameOfLifeColumn> columns = new ArrayList<>();
    ArrayList<GameOfLifeRow> rows = new ArrayList<>();

    @Test
    void countAliveAndDeadCells() {

        for (int i = 0; i < 2; i++){
            rows.add(new GameOfLifeRow(i));
            for (int j = 0; j < 3; j++){
                if (i == 0) {
                    columns.add(new GameOfLifeColumn(j));
                }
            }
        }

        GameOfLifeCell [][] testBoard = {
                {new GameOfLifeCell(false,gameOfLifeBoardTest,rows.get(0),columns.get(0)),
                        new GameOfLifeCell(false,gameOfLifeBoardTest,rows.get(0),columns.get(1)),
                        new GameOfLifeCell(false,gameOfLifeBoardTest,rows.get(0),columns.get(2)),},
                {new GameOfLifeCell(false, gameOfLifeBoardTest, rows.get(1), columns.get(0)),
                        new GameOfLifeCell(false, gameOfLifeBoardTest, rows.get(1), columns.get(1)),
                        new GameOfLifeCell(false, gameOfLifeBoardTest, rows.get(1), columns.get(2))},
        };

        gameOfLifeBoardTest.setBoard(testBoard);

        GameOfLifeRow row = rows.getFirst();
        ArrayList<GameOfLifeCell> listOfRow = row.getRow();
        for (int i = 0; i < listOfRow.size(); i++) {
            if (i == 1 || i == 2) {
                listOfRow.get(i).updateState(true);
                continue;
            }
            listOfRow.get(i).updateState(false);
        }
        assertEquals(row.countAliveCells(),2);
        assertEquals(row.countDeadCells(),listOfRow.size()-2);
    }
}