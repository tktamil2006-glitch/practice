import java.util.HashMap;

public class Task15 {
     public static void main(String[] args) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        hm.put(1, 24);
        hm.put(2, 89);
        hm.put(3, 15);
        hm.put(4, 11);
        hm.put(5, 9);
        System.out.println(hm);
        hm.put(2, 10);
        System.out.println(hm);
        hm.put(2, hm.get(2)-2);
        System.out.println(hm.get(4));
        for (Integer i : hm.keySet()) {
            if (hm.get(i) >50){
                System.out.println(i);
            }

        }
        System.out.println(hm.entrySet());
    }
}
