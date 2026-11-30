import java.util.HashMap;

public class Task13 {
    public static void main(String[] args) {
        HashMap<String,Integer> hm=new HashMap<>();
        hm.put("madhan", 24);
        hm.put("kishore", 89);
        hm.put("abhi", 15);
        hm.put("jahnavi", 11);
        hm.put("ganga", 99);
        System.out.println(hm);
        hm.put("abhi", 10);
        System.out.println(hm);
        System.out.println(hm.get("kishore"));
        hm.remove("ganga");
        System.out.println(hm);
        Integer sum=0;
        for (Integer i : hm.values()) {
            sum+=i;

        }
        System.out.println(sum);

    }
    
}
