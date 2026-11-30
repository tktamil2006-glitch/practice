public class Task9
 {
    public static void main(String[] args) {
        NameExtractor n=new NameExtractor();
        System.out.println(n.fullName.substring(0, 4));
        System.out.println(n.fullName.substring(5,9));
        
        System.out.println(n.fullName.substring(10));
        


    }
}

class NameExtractor{
    String fullName = "Java Full Stack Developer";


} 