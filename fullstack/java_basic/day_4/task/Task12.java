import java.util.LinkedHashSet;

public class Task12 {
    public static void main(String[] args) {
        LinkedHashSet <Integer> lh=new LinkedHashSet<>();
        lh.add(108);
        lh.add(98);
        lh.add(78);
        lh.add(99);
        lh.add(11);
        lh.add(54);
        System.out.println(lh);
        lh.add(21);
        lh.remove(88);
        System.out.println(lh.contains(98));
        System.out.println(lh);
    }
    
}
