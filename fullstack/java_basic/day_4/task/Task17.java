import java.util.TreeMap;

public class Task17 {
    public static void main(String[] args) {
        TreeMap <Integer,String> tm=new TreeMap<>();
        tm.put(1, "dinesh");
        tm.put(2, "likith");
        tm.put(3, "bhavana");
        tm.put(4,"kishore");
        tm.put(5,"Sruthi");
        System.out.println(tm);
        tm.put(5,"jeevan");
        System.out.println(tm);
        tm.remove(4);
        System.out.println(tm.descendingMap());
        System.out.println(tm.firstKey());
        System.out.println(tm.lastKey());
        System.out.println(tm.subMap(1, 3));

    }
}
