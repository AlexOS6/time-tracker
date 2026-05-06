package ie.alexos.timetracker;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;


public class TimerStorage {
    public void save(boolean running, long startTime, long elapsedBeforePause) {
        Properties props = new Properties();

        props.setProperty("running", String.valueOf(running));
        props.setProperty("startTime", String.valueOf(startTime));
        props.setProperty("elapsedBeforePause", String.valueOf(elapsedBeforePause));

        try (FileOutputStream output = new FileOutputStream("timetracker.properties")) {
            props.store(output, "Timer State");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public Properties load() {
        Properties props = new Properties();

        File file = new File("timetracker.properties");
        if (!file.exists()) {
            return props;
        }
        try (FileInputStream input = new FileInputStream(file)) {
            props.load(input);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return props;
    }
}
