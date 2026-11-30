
public class Task2 {
    public static void main(String[] args) {
        new StudentName();
    }
}
class StudentName {
    String name="kishore";
    StudentName(){
        System.out.println(name.length());
        System.out.println(name.charAt(0));
        System.out.println(name.charAt(name.length()-1));
        System.out.println(name.charAt(4));
        
    }
}