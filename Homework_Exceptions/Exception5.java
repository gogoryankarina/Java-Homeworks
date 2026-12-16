import java.util.Scanner;

public class Exception5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter a number: ");
            int num = sc.nextInt();

            if (num < 0) {
                throw new IllegalArgumentException();
            }

            System.out.println("Square root: " + Math.sqrt(num));

        } catch (Exception e) {
            System.out.println("Invalid number");

        } finally {
            System.out.println("Good bye");
        }
    }
}
