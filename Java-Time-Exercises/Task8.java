import java.time.LocalTime;
import java.time.Duration;

public class Main {
    public static void main(String[] args) {

        LocalTime start = LocalTime.parse("08:00");
        LocalTime end = LocalTime.parse("15:45");

        Duration difference = Duration.between(start, end);

        System.out.println("Hours: " + difference.toHours());
        System.out.println("Minutes: " + difference.toMinutesPart());
    }
}
