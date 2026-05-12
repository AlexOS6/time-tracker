package ie.alexos.timetracker;

import javafx.scene.control.Alert;

import java.io.*;
import java.time.*;

/**
 * Handles exporting time tracking reports to a "_Report.txt file.
 */
public class Exporter {

    /**
     * Exports the total tracked time for the current month to a "_Report.txt" file.
     * <p>
     *     Displays error alert if report cannot be created/exported.
     * </p>
     * @param totalTime the total time tracked
     */
    public void exportReport(long totalTime) {
        String month = YearMonth.now().getMonth().toString();
        month = month.charAt(0) + month.substring(1).toLowerCase();

        String report =
                month + " Work Report\n" + "Total Time:\n" + TimeUtil.formatTime(totalTime);

        try (FileWriter writer = new FileWriter(month + "_Report.txt")) {
            writer.write(report);
        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Export Failed");
            alert.setHeaderText("Could not create report file");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }
}
