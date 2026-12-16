import java.util.Scanner;

public class Exception11 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter a string: ");
            String str = sc.nextLine();

            if (str == null || str.isEmpty()) {
                throw new IllegalArgumentException(
                    "Input string cannot be empty!"
                );
            }

            System.out.println("Uppercase: " + str.toUpperCase());

            String reversed = new StringBuilder(str)
                    .reverse().toString();

            System.out.println("Reversed: " + reversed);

            int vowels = 0;

            for (char c : str.toLowerCase().toCharArray()) {
                if ("aeiou".indexOf(c) != -1) {
                    vowels++;
                }
            }

            System.out.println("Number of vowels: " + vowels);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }
}
