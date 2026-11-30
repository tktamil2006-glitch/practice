
import java.util.HashSet;

public class Task8 {
    public static void main(String[] args) {
        HashSet<String> hs=new HashSet<>();
        hs.add("gate");
        hs.add("std");
        hs.add("mobile");
        hs.add("cable");
        hs.add("gate");
        System.out.println(hs);
        hs.remove("std");
        System.out.println(hs.contains("mobile"));
        System.out.println(hs);
        System.out.println(hs.size());
    }


    
}
