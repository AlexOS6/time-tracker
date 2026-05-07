package ie.alexos.timetracker;

public class TimeUtil {
    public static String formatTime(long ms) {
        long s =  ms / 1000;
        long hours = s / 3600;
        long minutes = s % 3600 / 60;
        long seconds = s % 60;
        long centiseconds = ms % 1000 / 10;

        return String.format("%02d:%02d:%02d.%02d", hours, minutes, seconds, centiseconds);
    }
}
