package org.example.controllers;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.binding.Bindings;
import javafx.beans.property.adapter.JavaBeanBooleanProperty;
import javafx.beans.property.adapter.JavaBeanBooleanPropertyBuilder;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Paint;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.example.converters.GameOfLifeCellStringConverter;
import org.example.dao.FileGameOfLifeBoardDao;
import org.example.data.GameOfLifeBoard;
import org.example.data.PlainGameOfLifeSimulator;
import org.example.exceptions.GameOfLifeControllerException;
import org.example.exceptions.GameOfLifeFileException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.text.MessageFormat;
import java.util.Objects;
import java.util.ResourceBundle;

public class BoardController {

    GameOfLifeBoard golb;
    GameOfLifeCellStringConverter converter = new GameOfLifeCellStringConverter();
    FileChooser fileChooser = new FileChooser();
    private boolean isRunning = false;
    private Timeline timeline;
    private static final Logger logger = LoggerFactory.getLogger(BoardController.class);

    @FXML
    private Menu file;

    @FXML
    private MenuItem save;

    @FXML
    private MenuItem load;

    @FXML
    private Label boardLabel;

    @FXML
    private Button simulationButton;

    @FXML
    private Button toggleRunButton;

    @FXML
    private Label aliveCellsLabel;

    @FXML
    private Label deadCellsLabel;

    @FXML
    private ResourceBundle bundle;

    @FXML
    private GridPane boardGrid;

    public void setData(int density, int width, int height, ResourceBundle bundle) {
        golb = new GameOfLifeBoard(width,height,density,new PlainGameOfLifeSimulator());
        logger.info("Created GameOfLifeBoard with dimensions: {}x{} and density: {}", width, height, density);
        this.bundle = bundle;
        timeline = new Timeline(
                new KeyFrame(Duration.seconds(1), _ -> golb.doSimulationStep())
        );
        timeline.setCycleCount(Animation.INDEFINITE);
        if (bundle != null) {
            file.setText(bundle.getString("menu.file"));
            save.setText(bundle.getString("menu.save"));
            load.setText(bundle.getString("menu.load"));
            boardLabel.setText(bundle.getString("board.label"));
            aliveCellsLabel.setText(bundle.getString("alive.cells"));
            deadCellsLabel.setText(bundle.getString("dead.cells"));
            simulationButton.setText(bundle.getString("button.simulation"));
        }
        try {
        renderBoard();
        } catch (GameOfLifeControllerException e) {
            logger.error("Failed to render GameOfLifeBoard ", e);
            showAlert(Objects.requireNonNull(bundle).getString(e.getMessageKey()), e.getMessage());
        }
    }

    private void renderBoard() throws GameOfLifeControllerException {
        boardGrid.getChildren().clear();

        int height = golb.getBoard().size();
        int width = golb.getBoard().getFirst().size();

        boardGrid.setHgap(40);
        boardGrid.setVgap(10);

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                Label label;

                try {
                    JavaBeanBooleanProperty cell = JavaBeanBooleanPropertyBuilder
                            .create()
                            .bean(golb.getCell(j, i))
                            .name("value")
                            .build();
                    String[] separateString = converter.toString(cell.get()).split(";");
                    label = new Label(separateString[0]);
                    label.textFillProperty().bind(
                            Bindings
                                    .createObjectBinding(
                                            () -> Paint.valueOf(converter
                                                    .toString(cell.get()).split(";")[1]),
                                    cell
                            )
                    );

                    label.textProperty().bind(
                            Bindings.createStringBinding(
                                    () -> converter.toString(cell.get()).split(";")[0],
                                    cell
                            )
                    );


                    if (height > 16) {
                        label.setStyle(label.getStyle() + "-fx-font-size: 15px;");
                    } else if (height > 13) {
                        label.setStyle(label.getStyle() + "-fx-font-size: 20px;");
                    } else {
                        label.setStyle(label.getStyle() + "-fx-font-size: 30px;");
                    }

                    boardGrid.add(label, j, i);
                    label.setOnMouseClicked(_ -> cell.set(!cell.get()));

                } catch (NoSuchMethodException e) {
                    throw new GameOfLifeControllerException("controllerError.noMethod",e);
                }
            }
        }
    }

    @FXML
    void simulateStep() {
        golb.doSimulationStep();
    }

    @FXML
    void save() {
        File file = fileChooser.showSaveDialog(new Stage());
        if (file != null) {
            try (FileGameOfLifeBoardDao dao = new FileGameOfLifeBoardDao(file.getAbsolutePath())) {
                dao.write(golb);
                logger.info("Successfully saved GameOfLifeBoard to file: {}", file.getAbsolutePath());
            } catch (GameOfLifeFileException e) {
                logger.error("Failed to save GameOfLifeBoard to file: {}", file.getAbsolutePath(), e);
                String message = MessageFormat.format(bundle.getString(e.getMessageKey()),e.getMessageArgs());
                showAlert(bundle.getString("fileError"), message);
            }
        }
    }

    @FXML
    void load() {
        File file = fileChooser.showOpenDialog(new Stage());
        if (file != null) {
            try (FileGameOfLifeBoardDao dao = new FileGameOfLifeBoardDao(file.getAbsolutePath())) {
                golb = dao.read();
                renderBoard();
                logger.info("Successfully loaded GameOfLifeBoard from file: {}", file.getAbsolutePath());
            } catch (GameOfLifeFileException e) {
                logger.error("Failed to load GameOfLifeBoard from file: {}", file.getAbsolutePath(), e);
                String message = MessageFormat.format(bundle.getString(e.getMessageKey()),e.getMessageArgs());
                showAlert(bundle.getString("fileError"), message);
            } catch (GameOfLifeControllerException e) {
                logger.error("Failed to render GameOfLifeBoard ", e);
                showAlert(bundle.getString("nomethod"), e.getMessage());
            }
        }
    }

    @FXML
    void toggleRun() {
        if (isRunning) {
            toggleRunButton.setText(bundle.getString("button.run"));
            toggleRunButton.setStyle("-fx-background-color: green");
            timeline.stop();
            isRunning = false;
        } else {
            toggleRunButton.setText(bundle.getString("button.stop"));
            toggleRunButton.setStyle("-fx-background-color: red");
            timeline.play();
            isRunning = true;
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
