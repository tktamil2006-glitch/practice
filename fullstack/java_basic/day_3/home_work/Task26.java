class Manager {
}
class Developer {
}
public class Task26 {
    public static void main(String[] args) {
        Object obj1 = new Developer();
        try {
            Manager m1 = (Manager) obj1;
        } catch (ClassCastException e) {
            System.out.println("Invalid Employee Role Conversion");
        }
        Object obj2 = new Manager();
        try {
            Manager m2 = (Manager) obj2;
        } catch (ClassCastException e) {
            System.out.println("Invalid Employee Role Conversion");
        }
    }
}