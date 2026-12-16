import java.util.Scanner;

public class Exception2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter array size: ");
            int n = sc.nextInt();

            int[] arr = new int[n];
            int sum = 0;

            for (int i = 0; i < n; i++) {
                System.out.print("Enter number: ");
                arr[i] = sc.nextInt();
                sum += arr[i];
            }

            System.out.println("Sum: " + sum);

        } catch (Exception e) {
            System.out.println("Error: Please enter valid integers!");
        }
    }
}
