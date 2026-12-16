import java.time.LocalDate;
import java.time.DayOfWeek;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a date (yyyy-MM-dd): ");
        String input = scanner.nextLine();

        LocalDate date = LocalDate.parse(input);

        DayOfWeek day = date.getDayOfWeek();

        if (day == DayOfWeek.SATURDAY) {
            System.out.println("It's Saturday!");
        } else if (day == DayOfWeek.SUNDAY) {
            System.out.println("It's Sunday!");
        } else {
            System.out.println("It's a weekday.");
        }
    }
}
