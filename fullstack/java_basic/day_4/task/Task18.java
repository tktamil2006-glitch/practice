import java.util.TreeMap;

public class Task18 {
    public static void main(String[] args) {
        TreeMap<Integer,Integer> tm=new TreeMap<>();
        tm.put(1, 24);
        tm.put(2, 89);
        tm.put(3, 15);
        tm.put(4, 11);
        tm.put(5, 9);
        System.out.println(tm);
        tm.put(2, 10);  
        System.out.println(tm);
        System.out.println(tm.lastEntry());
        System.out.println(tm.firstEntry());
        System.out.println(tm.subMap(2, 4));
        System.out.println(tm.descendingMap());

    }
}
