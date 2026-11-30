import java.util.LinkedHashSet;

public class Task25 {
    public static void main(String[] args) {
        LinkedHashSet<String> lhs = new LinkedHashSet<>();
        lhs.add("Laptop");
        lhs.add("Phone");
        lhs.add("Watch");
        lhs.add("Shoes");
        lhs.add("Headphones");
        lhs.add("Phone");
        System.out.println(lhs);
        System.out.println(lhs.contains("Watch"));
        lhs.remove("Shoes");
        System.out.println(lhs);
        System.out.println(lhs.size());
    }
}