
import java.util.ArrayList;

public class Task1 {
    public static void main(String[] args) {
        ArrayList<String> arr=new ArrayList<>();
        arr.add("dinesh");
        arr.add("kiran");
        arr.add("madhan");
        arr.add("kishore");
        arr.add("loka");
        arr.add("damu");
        arr.add("sruthi");
        arr.add("mahesh");
        arr.add("alluarjun");
        arr.add("vijay");
        arr.add("nikhil");

        System.out.println(arr);
        arr.set(4,"likith");
        arr.remove("dinesh");
        arr.set(3, "raghava");
        System.out.println(arr.contains("dinesh"));
        System.out.println(arr.size());

    }
}
