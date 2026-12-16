import java.util.Scanner;

public class Exception7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter your age: ");
            int age = sc.nextInt();

            if (age < 0 || age > 120) {
                throw new IllegalArgumentException(
                    "Age must be between 0 and 120!"
                );
            }

            System.out.println("Your age: " + age);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
