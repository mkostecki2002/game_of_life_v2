package org.example;

import javafx.fxml.FXML;

import javafx.scene.control.*;
import javafx.scene.layout.*;


public class BoardController {
    private int density;
    private int width, height;

    @FXML
    private GridPane boardGrid;

    public void setData(int density, int width, int height) {
        this.density = density;
        this.width = width;
        this.height = height;

        GameOfLifeBoard golb = new GameOfLifeBoard(width,height,density,new PlainGameOfLifeSimulator());

        boardGrid.setHgap(40);
        boardGrid.setVgap(10);

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                Label label;
                if (golb.get(i,j)) {
                    label = new Label("o");
                    label.setStyle("-fx-text-fill: green;");
                } else {
                    label = new Label("x");
                    label.setStyle("-fx-text-fill: blue;");
                }
                if (width > 16) {
                    label.setStyle(label.getStyle() + "-fx-font-size: 15px;");
                } else if (width > 13) {
                    label.setStyle(label.getStyle() + "-fx-font-size: 20px;");
                } else {
                    label.setStyle(label.getStyle() + "-fx-font-size: 30px;");
                }
                boardGrid.add(label, i, j);
            }
        }
    }

}
