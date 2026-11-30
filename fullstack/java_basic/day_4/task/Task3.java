import java.util.ArrayList;

public class Task3 {
    public static void main(String[] args) {
        ArrayList<String > arr =new ArrayList<>();
        arr.add("dinesh");
        arr.add("kiran");
        arr.add("madhan");
        arr.add("kishore");
        arr.add("loka");
        arr.add("damu");
        System.out.println("presentees ");
        System.out.println(arr);
        arr.remove("madhan");
        System.out.println(arr);
        System.out.println(arr.contains("dinesh"));
        System.out.println(arr.size());
        for (int i = arr.size() - 1; i >= 0; i--){
            System.out.println(arr.get(i));
        }

    }
}
