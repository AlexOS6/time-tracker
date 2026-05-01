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

public class Main extends Application {
    private long startTime;
    private long elapsedBeforePause = 0;
    private boolean running = false;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        Label label = new Label("00:00:00");
        Button startButton = new Button("Start");

        Timeline timeline = new Timeline(
                new KeyFrame(Duration.millis(100), _ -> {
                    if (running) {
                        long elapsed = System.currentTimeMillis() - startTime;
                        label.setText(formatTime(elapsed));
                    }
                })
        );

        startButton.setOnAction(e -> {
            if (!running) {
                startTime = System.currentTimeMillis() - elapsedBeforePause;
                running = true;
                startButton.setText("Pause");
            } else  {
                elapsedBeforePause = System.currentTimeMillis() - startTime;
                label.setText(formatTime(elapsedBeforePause));
                running = false;
                startButton.setText("Start");
            }
        });

        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        VBox root = new VBox(10, label, startButton);
        Scene scene = new Scene(root, 400, 200);

        scene.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.SPACE) {
                startButton.fire();
            }
        });

        root.setAlignment(Pos.CENTER);
        stage.setScene(scene);
        stage.setTitle("Tracker");
        stage.show();
    }

    private String formatTime(long ms) {
        long sec = ms / 1000;
        long hours = sec / 3600;
        long minutes = sec % 3600 / 60;
        long seconds = sec % 60;
        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }
}
