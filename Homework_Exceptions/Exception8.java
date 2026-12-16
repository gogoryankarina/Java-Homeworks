import java.util.Scanner;

public class Exception8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter email: ");
            String email = sc.nextLine();

            String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

            if (!email.matches(regex)) {
                throw new IllegalArgumentException("Invalid email address!");
            }

            System.out.println("Valid email!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
