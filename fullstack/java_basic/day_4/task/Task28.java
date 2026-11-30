import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Task28 {
    public static void main(String[] args) {
        LinkedHashMap<Integer, String> lhm = new LinkedHashMap<>();
        lhm.put(101, "Order Placed");
        lhm.put(102, "Order Placed");
        lhm.put(103, "Order Placed");
        lhm.put(104, "Order Placed");
        lhm.put(105, "Order Placed");
        System.out.println(lhm);

        lhm.put(101, "Delivered");
        lhm.put(102, "Out for Delivery");
        lhm.put(103, "Packed");
        lhm.put(104, "Preparing");
        System.out.println(lhm);

        int searchId = 102;
        if (lhm.containsKey(searchId)) {
            System.out.println("Order " + searchId + " : " + lhm.get(searchId));
        } else {
            System.out.println("Order not found");
        }

        lhm.remove(105);

        System.out.println("Active Orders:");
        for (Map.Entry<Integer, String> i : lhm.entrySet()) {
            System.out.println(i.getKey() + " : " + i.getValue());
        }

        HashMap<String, Integer> count = new HashMap<>();
        for (String status : lhm.values()) {
            count.put(status, count.getOrDefault(status, 0) + 1);
        }
        System.out.println("Status Count: " + count);
    }
}