package org.example;

import javafx.fxml.FXML;

import javafx.scene.control.*;
import javafx.scene.layout.*;


public class BoardController {
    private int density;
    private int width, height;

    @FXML
    private AnchorPane header;

    @FXML
    private Pane leftMargin, rightMargin;

    @FXML
    private GridPane boardGrid;

    @FXML
    public void initialize() {
        BorderPane root = (BorderPane) boardGrid.getParent();
        root.sceneProperty().addListener((observable, oldScene, newScene) -> {
            if (newScene != null) {
                newScene.widthProperty().addListener((obs, oldWidth, newWidth) -> updateLayout(newWidth.doubleValue(), newScene.getHeight()));
                newScene.heightProperty().addListener((obs, oldHeight, newHeight) -> updateLayout(newScene.getWidth(), newHeight.doubleValue()));
            }
        });
    }

    public void setData(int density, int width, int height) {
        this.density = density;
        this.width = width;
        this.height = height;

        //Tutaj tworze obiekt GameOfLifeBoard z odpowiednimi parametrami i go wyswietlam
        GameOfLifeBoard golb = new GameOfLifeBoard(width,height,density,new PlainGameOfLifeSimulator());

        boardGrid.setHgap(10);
        boardGrid.setVgap(10);

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                Label label;
                if (golb.get(i,j)) {
                    label = new Label("o");
                } else {
                    label = new Label("x");
                }
                boardGrid.add(label, i, j);
            }
        }
    }

    public void updateLayout(double width, double height) {
        header.setPrefHeight(height * 0.1);
        leftMargin.setPrefWidth(width * 0.3);
        rightMargin.setPrefWidth(width * 0.3);
    }
}
