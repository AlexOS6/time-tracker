package ie.alexos.timetracker;

/**
 * Utility class to format tracked time into a readable timer format.
 * Converts elapsed time from milliseconds to traditional hh:mm:ss.00 format
 */
public class TimeUtil {

    /**
     * Formats time from milliseconds to a readable format.
     * - HH: hours
     * - mm: minutes
     * - ss: seconds
     * - 00: centiseconds
     * @param ms time duration in milliseconds
     * @return formatted String in HH:mm:ss.00 format
     */
    public static String formatTime(long ms) {
        long s =  ms / 1000;
        long hours = s / 3600;
        long minutes = s % 3600 / 60;
        long seconds = s % 60;
        long centiseconds = ms % 1000 / 10;

        return String.format("%02d:%02d:%02d.%02d", hours, minutes, seconds, centiseconds);
    }
}
