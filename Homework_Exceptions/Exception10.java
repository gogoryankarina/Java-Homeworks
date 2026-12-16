import java.io.File;
import java.util.Scanner;

public class Exception10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter file name: ");
            String fileName = sc.nextLine();

            File file = new File(fileName);
            Scanner reader = new Scanner(file);

            int count = 0;

            while (reader.hasNext()) {
                reader.next();
                count++;
            }

            reader.close();

            System.out.println("Number of words: " + count);

        } catch (Exception e) {
            System.out.println("Error: Cannot read file!");
        }
    }
}
