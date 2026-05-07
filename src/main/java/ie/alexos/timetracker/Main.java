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

public class Main extends Application {
    private long startTime;
    private long elapsedBeforePause;
    private boolean running;

    private static final String ZERO = "00:00:00.00";

    TimerStorage storage = new TimerStorage();
    Exporter exporter = new Exporter();

    String buttonStyle =
            "-fx-font-size: 14px;" +
            "-fx-background-radius: 8;" +
            "-fx-text-fill: white;";

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {

        Properties props = storage.load();
        running = Boolean.parseBoolean(props.getProperty("running", "false"));
        startTime = Long.parseLong(props.getProperty("startTime", "0"));
        elapsedBeforePause = Long.parseLong(props.getProperty("elapsedBeforePause", "0"));

        Label label = new Label(ZERO);
        label.setStyle(
                "-fx-font-family: monospace;" +
                "-fx-font-size: 56px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: white;");

        Button startButton = new Button("Start");
        Button resetButton = new Button("Reset");
        Button exportButton = new Button("Export");

        startButton.setStyle(buttonStyle + "-fx-background-color: #2ecc71;");
        startButton.setPrefSize(60, 30);
        resetButton.setStyle(buttonStyle + "-fx-background-color: #5dade2;");
        resetButton.setPrefSize(60, 30);
        exportButton.setStyle(buttonStyle + "-fx-background-color: #ffbd52;");
        exportButton.setPrefSize(60, 30);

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
        root.setStyle("-fx-background-color: #1e1e1e;");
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

        stage.setScene(scene);
        stage.setMinWidth(500);
        stage.setMinHeight(300);
        stage.setTitle("Tracker");
        stage.show();

        stage.setOnCloseRequest(e -> {
            storage.save(running, startTime, elapsedBeforePause);
        });
    }

    private void updateButton(Button button) {
        if (running) {
            button.setText("Pause");
            button.setStyle(buttonStyle + "-fx-background-color: #e74c3c;");
        } else  {
            button.setText("Start");
            button.setStyle(buttonStyle + "-fx-background-color: #2ecc71;");
        }
    }
}
