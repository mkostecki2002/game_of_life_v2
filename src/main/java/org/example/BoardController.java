package org.example;

import javafx.beans.property.BooleanProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class BoardController {

    GameOfLifeBoard golb;
    GameOfLifeCellStringConverter converter = new GameOfLifeCellStringConverter();

    @FXML
    private GridPane boardGrid;

    public void setData(int density, int width, int height) {
        golb = new GameOfLifeBoard(width,height,density,new PlainGameOfLifeSimulator());

        boardGrid.setHgap(40);
        boardGrid.setVgap(10);

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                Label label;

                BooleanProperty cellProperty = GameOfLifeCellAdapter.createBooleanPropertyGameOfLifeCell(golb.getCell(j,i));

                String[] separateString = converter.toString(cellProperty.get()).split(";");
                label = new Label(separateString[0]);
                label.setStyle("-fx-text-fill: " + separateString[1] + ";");


                if (height > 16) {
                    label.setStyle(label.getStyle() + "-fx-font-size: 15px;");
                } else if (height > 13) {
                    label.setStyle(label.getStyle() + "-fx-font-size: 20px;");
                } else {
                    label.setStyle(label.getStyle() + "-fx-font-size: 30px;");
                }
                boardGrid.add(label, j, i);

                label.setOnMouseClicked(mouseEvent -> updateLabel(label, cellProperty));
            }
        }

    }

    public void updateLabel(Label label, BooleanProperty cell) {
        cell.set(!cell.get());
        String [] separateString = converter.toString(cell.get()).split(";");
        label.setText(separateString[0]);
        label.setStyle(label.getStyle() + "-fx-text-fill: " + separateString[1] + ";");
    }
}
