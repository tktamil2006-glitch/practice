import java.util.TreeSet;

public class Task24 {
    public static void main(String[] args) {
        TreeSet<String> ts = new TreeSet<>();
        ts.add("Java");
        ts.add("Python");
        ts.add("React");
        ts.add("SQL");
        ts.add("MongoDB");
        ts.add("C");
        ts.add("Java");
        System.out.println(ts);
        ts.remove("React");
        System.out.println(ts);
        System.out.println(ts.contains("Python"));
        System.out.println(ts.first());
        System.out.println(ts.last());
        System.out.println(ts.descendingSet());
    }
}