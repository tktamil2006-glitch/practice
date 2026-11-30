import java.util.Scanner;
class StudentRegistration {
    String studentName;
    int age;
    String marks;
    String[] subjects = {"Java", "Python", "DBMS", "Operating Systems"};
    void registerStudent(Scanner scanner) {
        try {
            System.out.print("Enter student name: ");
            String nameInput = scanner.nextLine();
            studentName = nameInput.equalsIgnoreCase("null") ? null : nameInput;
            if (studentName == null) {
                throw new NullPointerException("Student name cannot be null");
            }
            int nameLength = studentName.length();
            System.out.print("Enter age: ");
            age = Integer.parseInt(scanner.nextLine());
            if (age <= 0) {
                throw new IllegalArgumentException("Age must be greater than zero");
            }
            System.out.print("Enter marks: ");
            marks = scanner.nextLine();
            int parsedMarks = Integer.parseInt(marks);
            System.out.print("Enter subject position (0-3): ");
            int position = Integer.parseInt(scanner.nextLine());
            String selectedSubject = subjects[position];
            System.out.println("Name: " + studentName + " (Length: " + nameLength + ")");
            System.out.println("Age: " + age);
            System.out.println("Marks: " + parsedMarks);
            System.out.println("Subject: " + selectedSubject);
            System.out.println("Student Registration Completed");
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException: Invalid numeric input");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: Invalid subject position");
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException: " + e.getMessage());
        }
    }
}
public class Task30 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentRegistration student = new StudentRegistration();
        student.registerStudent(scanner);
        scanner.close();
    }
}