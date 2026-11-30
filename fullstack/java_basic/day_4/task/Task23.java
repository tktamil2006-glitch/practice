import java.util.HashSet;

public class Task23 {
    public static void main(String[] args) {
        HashSet<Integer> hs = new HashSet<>();
        hs.add(12);
        hs.add(35);
        hs.add(78);
        hs.add(82);
        hs.add(32);
        hs.add(33);
        hs.add(35);
        System.out.println(hs);
        hs.remove(12);
        System.out.println(hs.contains(32));
        System.out.println(hs);
        System.out.println(hs.size());

        HashSet<Integer> hs2 = new HashSet<>();
        hs2.add(35);
        hs2.add(82);
        hs2.add(91);
        hs2.add(45);

        HashSet<Integer> all = new HashSet<>(hs);
        all.addAll(hs2);
        System.out.println(all);

        hs.retainAll(hs2);
        System.out.println(hs);
    }
}