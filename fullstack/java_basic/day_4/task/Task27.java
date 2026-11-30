import java.util.TreeMap;

public class Task27 {
    public static void main(String[] args) {
        TreeMap<Integer, String> tm = new TreeMap<>();
        tm.put(103, "IT");
        tm.put(101, "HR");
        tm.put(105, "Finance");
        tm.put(102, "Marketing");
        tm.put(104, "Operations");
        System.out.println(tm);

        tm.put(102, "Sales");
        System.out.println(tm);

        int searchId = 103;
        if (tm.containsKey(searchId)) {
            System.out.println(searchId + " : " + tm.get(searchId));
        }

        tm.remove(104);
        System.out.println("Ascending: " + tm);
        System.out.println("First ID: " + tm.firstKey());
        System.out.println("Last ID: " + tm.lastKey());
        System.out.println("Descending: " + tm.descendingMap());
        System.out.println("Range (101 to 105): " + tm.subMap(101, 105));
    }
}