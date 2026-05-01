package ie.alexos.timetracker;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Main extends Application {
    private long startTime;
    private boolean running = false;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        Label label = new Label("00:00:00");
        Timeline timeline = new Timeline(
                new KeyFrame(Duration.millis(100), _ -> {
                    if (running) {
                        long elapsed = System.currentTimeMillis() - startTime;
                        label.setText(formatTime(elapsed));
                    }
                })
        );

        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        startTime = System.currentTimeMillis();
        running = true;

        VBox root = new VBox(label);
        Scene scene = new Scene(root, 400, 200);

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
