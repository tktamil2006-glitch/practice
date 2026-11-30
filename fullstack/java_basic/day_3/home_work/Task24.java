import java.util.Scanner;
public class Task24 {
    public static void main(String[] args) {
        String passengerName = "Rahul";
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a character position: ");
        try {
            int position = scanner.nextInt();
            char ch = passengerName.charAt(position);
            System.out.println("Character at position " + position + " is: " + ch);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Invalid position. String index out of bounds.");
        }
        scanner.close();
    }
}