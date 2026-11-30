import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Task29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a paragraph:");
        String text = sc.nextLine();

        text = text.toLowerCase().replaceAll("[^a-z0-9\\s]", "");
        String[] words = text.trim().split("\\s+");

        HashMap<String, Integer> hm = new HashMap<>();
        for (String w : words) {
            if (!w.isEmpty()) {
                hm.put(w, hm.getOrDefault(w, 0) + 1);
            }
        }

        String maxWord = "";
        int maxCount = 0;
        for (Map.Entry<String, Integer> i : hm.entrySet()) {
            System.out.println(i.getKey() + " : " + i.getValue());
            if (i.getValue() > maxCount) {
                maxCount = i.getValue();
                maxWord = i.getKey();
            }
        }

        System.out.println("Most Frequent Word: " + maxWord + " (" + maxCount + ")");
        System.out.println("Unique Words: " + hm.size());
        sc.close();
    }
}
