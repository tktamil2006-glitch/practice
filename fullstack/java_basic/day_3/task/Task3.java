public class Task3 {
    public static void main(String[] args) {
        TextConverter tc=new TextConverter();
        System.out.println(tc.message);
        System.out.println(tc.uc);
        System.out.println(tc.lc);
        
    }
}
class TextConverter{
    String  message = "Welcome to Java Programming";
    String uc=message.toUpperCase();
    String lc=message.toLowerCase();


} 