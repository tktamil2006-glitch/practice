import java.util.LinkedList;
 public class Linkedlist {
    public static void main(String[] args) {
        LinkedList <String> t=new LinkedList<>();
        t.add("dinesh");
        t.add("abhi");
        t.add("madhan");
        t.addFirst("bhavana");
        t.addLast("sruthi");

        System.out.println(t);
        t.removeFirst();
        t.removeLast();
        System.out.println(t);
    }
 }
