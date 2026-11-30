import java.util.ArrayList;
import java.util.Collections;
public class Task6 {
    public static void main(String[] args) {
        ArrayList<Double> prices = new ArrayList<>();
        prices.add(150.0);
        prices.add(499.99);
        prices.add(1200.50);
        prices.add(85.0);
        prices.add(320.0);
        prices.add(750.25);
        prices.add(99.99);
        prices.add(2100.0);
        prices.add(45.50);
        prices.add(600.0);
        System.out.println("All Product Prices: " + prices);
        prices.set(2, 1150.0);
        System.out.println("Updated Prices (Index 2 updated): " + prices);
        double maxPrice = Collections.max(prices);
        double minPrice = Collections.min(prices);
        System.out.println("Highest Price: " + maxPrice);
        System.out.println("Lowest Price: " + minPrice);
        double sum = 0;
        for (int i = 0; i < prices.size(); i++) {
            sum += prices.get(i);
        }
        double average = sum / prices.size();
        System.out.println("Average Price: " + average);
        Collections.sort(prices);
        System.out.println("Sorted Prices (Ascending): " + prices);
        double minRange = 100.0;
        double maxRange = 800.0;
        System.out.print("Prices between " + minRange + " and " + maxRange + ": ");
        for (int i = 0; i < prices.size(); i++) {
            double p = prices.get(i);
            if (p >= minRange && p <= maxRange) {
                System.out.print(p + " ");
            }
        }
        System.out.println();
    }
}
