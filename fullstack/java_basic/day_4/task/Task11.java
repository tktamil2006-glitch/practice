
import java.util.LinkedHashSet;

public class Task11 {
    public static void main(String[] args) {
        LinkedHashSet <String> lh=new LinkedHashSet<>();
        lh.add("madhan");
        lh.add("jali");
        lh.add("pushpa");
        lh.add("bunny");
        lh.add("rudhra");
        lh.add("kishore");
        System.out.println(lh);
        lh.add("bhavana");
        lh.remove("rudhra");
        System.out.println(lh.contains("bunny"));
        System.out.println(lh);
    }
}
