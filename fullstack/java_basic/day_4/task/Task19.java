import java.util.LinkedHashMap;
import java.util.TreeMap;

public class Task19 {
    public static void main(String[] args) {
        LinkedHashMap <Integer,String> lm=new LinkedHashMap<>();
        lm.put(1, "dinesh");
        lm.put(2, "likith");
        lm.put(3, "bhavana");
        lm.put(4,"kishore");
        lm.put(5,"Sruthi");
        System.out.println(lm);
        lm.put(5,"jeevan");
        System.out.println(lm);
        lm.remove(4);
        System.out.println(lm.containsKey(3));
    }
}
