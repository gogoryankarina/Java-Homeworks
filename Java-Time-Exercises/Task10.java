import java.time.ZoneId;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        Set<String> zones = ZoneId.getAvailableZoneIds();

        for (String zone : zones) {
            System.out.println(zone);
        }

        System.out.println("Total time zones: " + zones.size());
    }
}
