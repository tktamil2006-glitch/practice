public class Task22 {
    String studentName = null;
    void checkNameLength() {
        try {
            int length = studentName.length();
            System.out.println("Name length is: " + length);
        } catch (NullPointerException e) {
            System.out.println("Student name is not available");
        }
    }
    public static void main(String[] args) {
        Task22 student1 = new Task22();
        student1.checkNameLength();
        Task22 student2 = new Task22();
        student2.studentName = "John Doe";
        student2.checkNameLength();
    }
}