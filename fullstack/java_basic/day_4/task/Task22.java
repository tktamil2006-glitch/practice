import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

public class Task22 {
    public static void main(String[] args) {
        LinkedList <String>al=new LinkedList<>();
        al.addLast("sinesh");
        al.addLast("bhi");
        al.addLast("raju");
        al.addLast("ravi");
        al.addFirst("giri");
        System.out.println(al);
        al.removeFirst();
        System.out.println(al);
        System.out.println(al.peek());
        al.remove("ravi");
        System.out.println(al.size());
        while (al.isEmpty()) {
            al.pop();
            
        }

    }
}
