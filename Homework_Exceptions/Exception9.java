import java.util.Scanner;

public class Exception9 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter first integer: ");
            int a = sc.nextInt();

            System.out.print("Enter second integer: ");
            int b = sc.nextInt();

            if (b <= 0) {
                throw new ArithmeticException(
                    "Second number must be positive!"
                );
            }

            System.out.println("Quotient: " + (a / b));

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
