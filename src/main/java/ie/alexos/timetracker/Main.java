package ie.alexos.timetracker;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.Properties;

/**
 * Entry point for the JavaFX TimeTracker application.
 * Handles UI setup, timer control, and data storage.
 */
public class Main extends Application {
    private long startTime;
    private long elapsedBeforePause;
    private boolean running;

    private static final String ZERO = "00:00:00.00";

    TimerStorage storage = new TimerStorage();
    Exporter exporter = new Exporter();

    /**
     * Launches the JavaFX application.
     * @param args not used in this application.
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Initialises the JavaFX application window.
     * - Loads saved timer state from storage.
     * - Builds the UI (label, buttons, layout).
     * - Sets the timer update loop.
     * - Sets up event handlers for user interaction.
     * - Restores previous session state.
     *
     * @param stage the primary stage for this application, onto which
     * the application scene can be set.
     */
    @Override
    public void start(Stage stage) {
        Properties props = storage.load();
        running = Boolean.parseBoolean(props.getProperty("running", "false"));
        startTime = Long.parseLong(props.getProperty("startTime", "0"));
        elapsedBeforePause = Long.parseLong(props.getProperty("elapsedBeforePause", "0"));

        Label label = new Label(ZERO);
        label.getStyleClass().add("timer-label");

        Button startButton = new Button("Start");
        Button resetButton = new Button("Reset");
        Button exportButton = new Button("Export");

        startButton.getStyleClass().add("start-button");
        resetButton.getStyleClass().add("reset-button");
        exportButton.getStyleClass().add("export-button");

        label.setText(TimeUtil.formatTime(elapsedBeforePause));
        updateButton(startButton);

        Timeline timeline = new Timeline(
                new KeyFrame(Duration.millis(10), e -> {
                    if (running) {
                        long elapsed = System.currentTimeMillis() - startTime;
                        label.setText(TimeUtil.formatTime(elapsed));
                    }
                })
        );

        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        startButton.setOnAction(e -> {
            if (!running) {
                startTime = System.currentTimeMillis() - elapsedBeforePause;
                running = true;
            } else {
                elapsedBeforePause = System.currentTimeMillis() - startTime;
                running = false;
                label.setText(TimeUtil.formatTime(elapsedBeforePause));
            }
            updateButton(startButton);
        });

        resetButton.setOnAction(e -> {
            running = false;
            startTime = 0;
            elapsedBeforePause = 0;

            label.setText(ZERO);
            updateButton(startButton);
        });

        exportButton.setOnAction(e -> {
            long currentTime;
            if (running) {
                currentTime = System.currentTimeMillis() - startTime;
            } else {
                currentTime = elapsedBeforePause;
            }
            exporter.exportReport(currentTime);
        });

        HBox buttonRow = new HBox(15, startButton, resetButton, exportButton);
        buttonRow.setAlignment(Pos.CENTER);

        VBox root = new VBox(40);
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(label, buttonRow);

        Scene scene = new Scene(root, 500, 250);
        scene.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.SPACE) {
                startButton.fire();
            }
            if (e.getCode() == KeyCode.R) {
                resetButton.fire();
            }
            if (e.getCode() == KeyCode.E) {
                exportButton.fire();
            }
        });

        scene.getStylesheets().add(
                getClass().getResource("/style.css").toExternalForm());
        stage.setScene(scene);
        stage.setMinWidth(500);
        stage.setMinHeight(300);
        stage.setTitle("Tracker");
        stage.show();

        stage.setOnCloseRequest(e -> {
            storage.save(running, startTime, elapsedBeforePause);
        });
    }

    // Updates the button design based on its state (paused or unpaused)
    private void updateButton(Button button) {
        button.getStyleClass().removeAll("start-button", "pause-button");
        if (running) {
            button.setText("Pause");
            button.getStyleClass().add("pause-button");
        } else  {
            button.setText("Start");
            button.getStyleClass().add("start-button");
        }
    }
}
