import java.util.Scanner;
public class Task23 {
    public static void main(String[] args) {
        String[] products = {"Laptop", "Mobile", "Headphones", "Keyboard", "Mouse"};
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a product position: ");
        try {
            int position = scanner.nextInt();
            System.out.println("Selected product: " + products[position]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid position. Array index out of bounds.");
        }
        scanner.close();
    }
}