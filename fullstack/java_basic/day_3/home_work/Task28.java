import java.util.Scanner;
import java.util.InputMismatchException;
public class Task28 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Enter marks for subject 1: ");
            int mark1 = scanner.nextInt();
            System.out.print("Enter marks for subject 2: ");
            int mark2 = scanner.nextInt();
            System.out.print("Enter marks for subject 3: ");
            int mark3 = scanner.nextInt();
            int total = mark1 + mark2 + mark3;
            double average = total / 3.0;
            System.out.println("Total marks: " + total);
            System.out.println("Average marks: " + average);
        } catch (InputMismatchException e) {
            System.out.println("Please enter numeric marks only");
        }
        scanner.close();
    }
}