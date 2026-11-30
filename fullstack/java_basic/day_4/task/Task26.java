import java.util.HashMap;
import java.util.Map;

public class Task26 {
    public static void main(String[] args) {
        HashMap<Integer, Double> hm = new HashMap<>();
        hm.put(101, 5000.0);
        hm.put(102, 12000.0);
        hm.put(103, 7500.0);
        hm.put(104, 3000.0);
        System.out.println(hm);

        int depAcc = 101;
        if (hm.containsKey(depAcc)) {
            hm.put(depAcc, hm.get(depAcc) + 2000.0);
        } else {
            System.out.println("Account not found");
        }

        int withAcc = 102;
        double amount = 4000.0;
        if (hm.containsKey(withAcc) && hm.get(withAcc) >= amount) {
            hm.put(withAcc, hm.get(withAcc) - amount);
        } else {
            System.out.println("Invalid account or insufficient balance");
        }

        int invalidAcc = 999;
        if (hm.containsKey(invalidAcc)) {
            hm.put(invalidAcc, hm.get(invalidAcc) + 1000.0);
        } else {
            System.out.println("Account " + invalidAcc + " not found");
        }

        System.out.println(hm.get(101));
        System.out.println(hm.getOrDefault(999, 0.0));

        hm.remove(104);

        for (Map.Entry<Integer, Double> i : hm.entrySet()) {
            System.out.println(i.getKey() + " : " + i.getValue());
        }

        double total = 0;
        for (double val : hm.values()) {
            total += val;
        }
        System.out.println("Total Balance: " + total);
    }
}