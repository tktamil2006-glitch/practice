import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

public class Task30 {
    public static void main(String[] args) {
        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("Madhan", 92);
        hm.put("Kishore", 85);
        hm.put("Abhi", 34);
        hm.put("Jahnavi", 92);
        hm.put("Ganga", 67);
        hm.put("Raju", 78);

        TreeSet<Integer> ts = new TreeSet<>(hm.values());

        System.out.println("All Students and Marks:");
        for (Map.Entry<String, Integer> i : hm.entrySet()) {
            System.out.println(i.getKey() + " : " + i.getValue());
        }

        int lowest = ts.first();
        int highest = ts.last();
        System.out.println("Highest Mark: " + highest);
        System.out.println("Lowest Mark: " + lowest);
        System.out.println("Unique Marks (Ascending): " + ts);

        System.out.println("Students scoring above 80:");
        for (Map.Entry<String, Integer> i : hm.entrySet()) {
            if (i.getValue() > 80) {
                System.out.println(i.getKey() + " : " + i.getValue());
            }
        }

        double sum = 0;
        int pass = 0;
        int fail = 0;
        for (int m : hm.values()) {
            sum += m;
            if (m >= 40) {
                pass++;
            } else {
                fail++;
            }
        }
        System.out.println("Class Average: " + (sum / hm.size()));

        System.out.println("Top-Performing Student(s):");
        for (Map.Entry<String, Integer> i : hm.entrySet()) {
            if (i.getValue() == highest) {
                System.out.println(i.getKey() + " : " + i.getValue());
            }
        }

        System.out.println("Passed: " + pass);
        System.out.println("Failed: " + fail);
    }
}