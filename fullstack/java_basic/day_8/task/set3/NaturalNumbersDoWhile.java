package java_basic.day_8.task.set3;
import java.util.Scanner;

public class NaturalNumbersDoWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of N: ");
        int n = sc.nextInt();

        int i = 1;
        if (n >= 1) {
            System.out.println("First " + n + " natural numbers:");
            do {
                System.out.print(i + " ");
                i++;
            } while (i <= n);
        } else {
            System.out.println("Please enter a positive integer greater than 0.");
        }
        sc.close();
    }
}