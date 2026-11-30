import java.util.LinkedHashMap;
import java.util.Map;
public class Task20 {
    public static void main(String[] args) {
        LinkedHashMap<String, Integer> lm = new LinkedHashMap<>();
        lm.put("Laptop", 24);
        lm.put("Mouse", 89);
        lm.put("Keyboard", 15);
        lm.put("Monitor", 11);
        lm.put("Headphones", 99);
        System.out.println(lm);
        lm.put("Keyboard", 57);
        System.out.println(lm);
        Integer sum = 0;
        for (Integer i : lm.values()) {
            sum += i;
        }
        System.out.println("Total Quantity: " + sum);
        Integer c = 0;
        String maxKey = "";
        for (Map.Entry<String, Integer> i : lm.entrySet()) {
            System.out.println(i.getKey() + " : " + i.getValue());
            if (c < i.getValue()) {
                c = i.getValue();
                maxKey = i.getKey();
            }
        }
        System.out.println("Highest Sales: " + maxKey + " = " + c);
        System.out.println(lm.get("Mouse"));
    }
}