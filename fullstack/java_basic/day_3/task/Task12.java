
public class Task12 {
   public static void main(String[] args) {
    FormValidator fv=new FormValidator();
    if(fv.name.isEmpty()){
        System.out.println(" name is required ");
    }
    else{
        System.out.println(" name is submiter sucess fully ");
    }
   }
    
}
class FormValidator {
    String name="";

} 