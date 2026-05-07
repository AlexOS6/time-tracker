package ie.alexos.timetracker;

import java.io.FileWriter;
import java.io.IOException;
import java.time.YearMonth;

public class Exporter {
    public void exportReport(long totalTime) {
        String month = YearMonth.now().getMonth().toString();
        month = month.charAt(0) + month.substring(1).toLowerCase();

        String report =
                month + " Work Report\n" + "Total Time:\n" + TimeUtil.formatTime(totalTime);

        try (FileWriter writer = new FileWriter(month + "_Report.txt")) {
            writer.write(report);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}
