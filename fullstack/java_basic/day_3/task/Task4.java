
public class Task4 {
    public static void main(String[] args) {
        PasswordChecker pc=new PasswordChecker();

        if(pc.password.equals(pc.confirmPassword)){
            System.out.println("matched ");
        }
        else{
            System.out.println("not matched ");
        }

    }
}
class PasswordChecker {
    String password ="example-password";
    String confirmPassword="example-password";

}