import java.time.LocalDate;
import java.time.Period;

public class Main {
    public static void main(String[] args) {
        String birthdate = "2005-06-15";

        LocalDate birthDate = LocalDate.parse(birthdate);
        LocalDate today = LocalDate.now();

        Period age = Period.between(birthDate, today);

        System.out.println("Your age: " + age.getYears());
    }
}
