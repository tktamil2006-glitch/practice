
public class Task5 {
    public static void main(String[] args) {
        UsernameValidator uv= new UsernameValidator();
        if(uv.username.equalsIgnoreCase(uv.enteredUsername)){
            System.out.println("user valid ");

        }
        else {
            System.out.println("user invalid");
        }
    }
}
class UsernameValidator{
    String username ="Admin";
    String enteredUsername="ADMIN";

}
