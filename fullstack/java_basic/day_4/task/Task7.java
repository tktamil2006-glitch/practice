import java.util.HashSet;

public class Task7 {
        public static void main(String[] args) {
            HashSet<Integer> hs=new HashSet<>();
            hs.add(28);
            hs.add(123);
            hs.add(56);
            hs.add(89);
            System.out.println(hs);
        hs.add(99);
        hs.remove(56);
        System.out.println(hs.contains(123));

        System.out.println(hs);
        System.out.println(hs.size());

    }
}
