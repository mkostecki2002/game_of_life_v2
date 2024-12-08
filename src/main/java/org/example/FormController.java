package org.example;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;


public class FormController {

    @FXML
    private Label valueOfBoardWidth;

    @FXML
    private Label valueOfBoardHeight;

    @FXML
    private ToggleGroup densityOfBoard;



    @FXML
    private Slider boardWidthSlider;

    @FXML
    private Slider boardHeightSlider;

    public enum OptionsOfDensity {
        LOW(10),
        MEDIUM(30),
        HIGH(50);

        private final int percent;

        OptionsOfDensity(int percent) {
            this.percent = percent;
        }
    }

    @FXML
    public void initialize() {
        valueOfBoardWidth.setText("" + (int) boardWidthSlider.getValue());

        boardWidthSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            valueOfBoardWidth.setText("" + newValue.intValue());
        });
        boardHeightSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            valueOfBoardHeight.setText("" + newValue.intValue());
        });
    }

    @FXML
    public void start() throws IOException {
        if (boardWidthSlider != null && boardHeightSlider != null && densityOfBoard.getSelectedToggle() != null) {
            RadioButton option = (RadioButton) densityOfBoard.getSelectedToggle();
            String name = option.getId();
            int valueOfWidth = (int) boardWidthSlider.getValue();
            int valueOfHeight = (int) boardHeightSlider.getValue();
            int valueOfDensity = switch (name) {
                case "LOW" -> OptionsOfDensity.LOW.percent;
                case "HIGH" -> OptionsOfDensity.HIGH.percent;
                default -> OptionsOfDensity.MEDIUM.percent;
            };

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/board.fxml"));
            Parent root = loader.load();

            BoardController boardController = loader.getController();
            boardController.setData(valueOfDensity,valueOfWidth,valueOfHeight);

            Stage stage = Main.getPrimaryStage();
            stage.getScene().setRoot(root);

            stage.setResizable(true);
            stage.setMaximized(true);
            stage.setTitle("Game Of Life");


        } else {
            throw new IOException();
        }
    }
}