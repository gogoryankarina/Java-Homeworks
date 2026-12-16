import java.util.Scanner;

public class Exception3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter first number: ");
            double a = sc.nextDouble();

            System.out.print("Enter second number: ");
            double b = sc.nextDouble();

            if (b == 0) {
                throw new ArithmeticException("Division by zero!");
            }

            System.out.println("Result: " + (a / b));

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
