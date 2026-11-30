import java.util.HashMap;
import java.util.Map;

public class Task14 {
   public static void main(String[] args) {
    HashMap<Integer,Integer> hm=new HashMap<>();
        hm.put(1, 24000);
        hm.put(2, 89000);
        hm.put(3, 15000);
        hm.put(4, 11000);
        hm.put(5, 90000);
        System.out.println(hm);
        hm.put(2, 1000000);
        hm.containsKey(4);
        System.out.println(hm);
        Integer highestSalary=0;
        Integer highestPaidId=0;

        for (Map.Entry<Integer, Integer> entry : hm.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
            if (entry.getValue() > highestSalary) {
                highestSalary = entry.getValue();
                highestPaidId = entry.getKey();
            }
        }
        System.out.println("heighest details "+highestPaidId +"  "+highestSalary);
        double sum=0;
        for (Integer i : hm.values()) {
            sum+=i;
        }
        System.out.println(sum);
   } 
}
