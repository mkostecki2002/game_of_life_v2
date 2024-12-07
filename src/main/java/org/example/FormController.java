package org.example;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;


public class FormController {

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
    private Slider boardWidthSlider, boardHeightSlider;

    @FXML
    private Label valueOfBoardWidth, valueOfBoardHeight;

    @FXML
    private ToggleGroup densityOfBoard;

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
            int valueOfWidth = (int) boardWidthSlider.getValue();
            int valueOfHeight = (int) boardHeightSlider.getValue();
            RadioButton option = (RadioButton) densityOfBoard.getSelectedToggle();
            String name = option.getId();
            int valueOfDensity = switch (name) {
                case "LOW" -> OptionsOfDensity.LOW.percent;
                case "HIGH" -> OptionsOfDensity.HIGH.percent;
                default -> OptionsOfDensity.MEDIUM.percent;
            };

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/board.fxml"));
            Parent root = loader.load();

            Stage stage = Main.getPrimaryStage();
            stage.getScene().setRoot(root);

            stage.setResizable(true);
            stage.setMaximized(true);
            stage.setTitle("Game Of Life");

            BoardController boardController = loader.getController();
            boardController.setData(valueOfDensity,valueOfWidth,valueOfHeight);
        } else {
            throw new IOException();
        }
    }
}