import java.util.ArrayList;
import java.util.Collections;

public class Task21 {
    public static void main(String[] args) {
        ArrayList <String>al=new ArrayList<>();
        al.add("math");
        al.add("java");
        al.add("python");
        al.add("c");
        al.add("hindhi");
        System.out.println(al);
        al.remove("c");
        System.out.println(al);
        al.set(2,"python3");
        System.out.println(al.contains("java"));
        System.out.println(al);
        System.out.println(al.size());
        Collections.reverse(al);
        System.out.println(al);

        

    }
}
