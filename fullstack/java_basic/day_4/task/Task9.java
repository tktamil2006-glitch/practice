import java.util.HashSet;
import java.util.TreeSet;

public class Task9 {
    public static void main(String[] args) {
        TreeSet<Integer> hs=new TreeSet<>();
            hs.add(28);
            hs.add(123);
            hs.add(56);
            hs.add(89);
            System.out.println(hs);
            hs.add(88);
            hs.remove(56);
            System.out.println(hs.last());
            System.out.println(hs.first());
            System.out.println(hs.higher(89));
            System.out.println(hs.lower(88));
            System.out.println(hs.headSet(88));
            System.out.println(hs.tailSet(89));
            System.out.println(hs.subSet(1,3));

    }
}
