package ie.alexos.timetracker;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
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
                "-fx-font-size: 48px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: white;");

        Button startButton = new Button("Start");
        startButton.setPrefSize(60, 30);
        startButton.setStyle("-fx-background-color: #2ecc71; -fx-text-fill: white;");

        Button resetButton = new Button("Reset");
        resetButton.setPrefSize(60, 30);
        resetButton.setStyle("-fx-background-color: #5dade2; -fx-text-fill: white;");

        Button exportButton = new Button("Export");
        exportButton.setPrefSize(60, 30);
        exportButton.setStyle("-fx-background-color: #ffbd52; -fx-text-fill: white;");

        label.setText(TimeUtil.formatTime(elapsedBeforePause));
        updateButton(startButton);

        Timeline timeline = new Timeline(
                new KeyFrame(Duration.millis(10), _ -> {
                    if (running) {
                        long elapsed = System.currentTimeMillis() - startTime;
                        label.setText(TimeUtil.formatTime(elapsed));
                    }
                })
        );

        resetButton.setOnAction(e -> {
            running = false;
            elapsedBeforePause = 0;
            startTime = 0;

            label.setText(ZERO);
            updateButton(startButton);
        });

        startButton.setOnAction(e -> {
            if (!running) {
                startTime = System.currentTimeMillis() - elapsedBeforePause;
                running = true;
            } else  {
                elapsedBeforePause = System.currentTimeMillis() - startTime;
                running = false;
                label.setText(TimeUtil.formatTime(elapsedBeforePause));
            }
            updateButton(startButton);
        });

        exportButton.setOnAction(e -> {
            long currentTime;
            if (running) {
                currentTime = System.currentTimeMillis() - startTime;
            } else  {
                currentTime = elapsedBeforePause;
            }

            exporter.exportReport(currentTime);
        });

        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        VBox root = new VBox(20, label, startButton,  resetButton,   exportButton);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #1e1e1e;");

        Scene scene = new Scene(root, 400, 200);
        scene.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.SPACE) {
                startButton.fire();
            }
            if (e.getCode() == KeyCode.R) {
                resetButton.fire();
            }
        });

        stage.setScene(scene);
        stage.setTitle("Tracker");
        stage.show();

        stage.setOnCloseRequest(e -> {
            storage.save(running, startTime, elapsedBeforePause);
        });
    }

    private void updateButton(Button button) {
        if (running) {
            button.setText("Pause");
            button.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white;");
        } else  {
            button.setText("Start");
            button.setStyle("-fx-background-color: #2ecc71; -fx-text-fill: white;");
        }
    }
}
