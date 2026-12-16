import java.util.Scanner;

public class Exception1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter an integer: ");
            int num = sc.nextInt();

            if (num == 0) {
                throw new ArithmeticException("Cannot divide by zero!");
            }

            System.out.println("Reciprocal: " + (1.0 / num));

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
