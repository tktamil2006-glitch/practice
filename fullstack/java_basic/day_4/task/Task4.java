
import java.util.LinkedList;

public class Task4 {
    public static void main(String[] args) {
        LinkedList <String>li=new LinkedList<>();
        li.add("s1");
        li.add("s2");
        li.add("s3");
        li.add("s4");
        li.add("s6");
        li.add("s5");
        System.out.println(li);
        li.addFirst("S0");
        li.addLast("s9");
        System.out.println(li);
        li.removeFirst();
        li.removeLast();
        System.out.println(li);
        System.out.println(li.getFirst());
        System.out.println(li.getLast());
        System.out.println(li.indexOf("s3"));
        System.out.println(li.removeFirst());
        
        System.out.println("execution done");



    }
}
