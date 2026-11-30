
public class Task6 {
    public static void main(String[] args) {
        EmailChecker ec=new EmailChecker();
        if(ec.email.contains("@")){
            System.out.println("contains '@'");
            if(ec.email.contains("gmail")){
                System.out.println("its a valig email ");
            }
            else{
                System.out.println("it dosent  contsi 'gmail 'so it is not considered as email");
            }
        }
        else{
            System.out.println("'@' is misssing its not considered as a proper mail.");
        }
    }
}
class EmailChecker{
    String email= "student@gmail.com";
}
