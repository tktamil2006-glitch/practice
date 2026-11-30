import java.util.ArrayList;

public  class Task2{
    public static void main(String[] args) {
        ArrayList<String> cart=new ArrayList<>();
        ArrayList<Integer> q=new ArrayList<>();

        cart.add("baloon");
        q.add(5);
        
        cart.add("spoon");
        q.add(7);
        cart.add("bottle");
        q.add(2);        
        cart.add("string");
        q.add(4);
        String st="spoon";
        int idx=cart.indexOf(st);
        if (idx!=-1){
            q.remove(idx);
            cart.remove(idx);

        }
        for(int i=0;i<q.size()-1;i++){
            System.out.println(cart.get(i)+"    "+q.get(i));
        }
        System.out.println(cart.contains(st));
        int qt=0;
        for(int i=0;i<q.size()-1;i++){
            qt+=q.get(i);
        }
        System.out.println(qt);
        q.clear();
        cart.clear();
        System.out.println("all items are checked out");
    }
}
