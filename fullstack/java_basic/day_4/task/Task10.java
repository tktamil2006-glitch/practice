import java.util.TreeSet;

public class Task10 {
    public static void main(String[] args) {
        TreeSet <Integer> ts=new TreeSet<>();
        ts.add(21);
        ts.add(35);
        ts.add(65);
        ts.add(21);
        ts.add(78);
        ts.add(66);
        ts.add(90);
        System.out.println(ts);
        System.out.println(ts.first());
        System.out.println(ts.last());
        System.out.println(ts.higher(78));
        System.out.println(ts.lower(35));
        System.out.println(ts.descendingSet());
        
    }
}
