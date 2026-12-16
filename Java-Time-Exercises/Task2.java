import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        String date = "2025-12-31";

        LocalDate parsedDate = LocalDate.parse(date);

        System.out.println("Parsed date: " + parsedDate);
    }
}
