

import java.util.HashMap;

public class Task16 {
    public static void main(String[] args) {
        HashMap<String,Double> hm=new HashMap<>();
        hm.put("madhan", 9876543210.0);
        hm.put("kishore",9638527410.0);
        hm.put("abhi", 8569741230.0);
        hm.put("jahnavi", 7456981230.0);
        hm.put("ganga",6547893210.0);
        System.out.println(hm);
        hm.put("abhi", 8974563210.0);
        System.out.println(hm);
        System.out.println(hm.get("abhi"));
        hm.remove("jahnavi");
        System.out.println(hm);
        System.out.println(hm.containsValue(9876543210.0));


    }
    
}
