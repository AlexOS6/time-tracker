package ie.alexos.timetracker;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;


/**
 * Handles <b>saving and loading</b> of timer state to and from a local file.
 *
 * It persists the stopwatch state so the timing data can be restored between sessions.
 */
public class TimerStorage {

    /**
     * Saves the current timer state to a properties file.
     *<p>
     *    Current timer state includes whether the timer is running,
     *    the starting time, and the elapsed time before the timer was paused.
     *</p>
     * @param running whether timer is running or not.
     * @param startTime the time when the timer was started.
     * @param elapsedBeforePause the accumulated time before pausing.
     */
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

    /**
     * Loads the saved timer state from the properties file.
     * If no saved file exists, an empty Properties object is returned.
     * <p>
     *     If the file exists but can't be read, the error is logged and an
     *     empty Properties object is returned.
     * </p>
     * @return properties containing saved timer state, or empty if none exists.
     */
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
