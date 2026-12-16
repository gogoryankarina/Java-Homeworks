import java.time.ZonedDateTime;
import java.time.ZoneId;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {

        LocalDateTime meeting = LocalDateTime.parse("2025-07-26T14:00");

        ZonedDateTime yerevanTime = meeting.atZone(ZoneId.of("Asia/Yerevan"));

        ZonedDateTime londonTime =
                yerevanTime.withZoneSameInstant(ZoneId.of("Europe/London"));

        ZonedDateTime losAngelesTime =
                yerevanTime.withZoneSameInstant(ZoneId.of("America/Los_Angeles"));

        System.out.println("Yerevan: " + yerevanTime);
        System.out.println("London: " + londonTime);
        System.out.println("Los Angeles: " + losAngelesTime);
    }
}
