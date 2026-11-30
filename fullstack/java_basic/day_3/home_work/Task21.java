public class Task21 {
    public static void main(String[] args) {
        ATM n=new ATM(0.0);
        
    }
}
class ATM {
    double  balance = 10000 ;
    double withdrawalAmount = 0;
    ATM(double am){
        withdrawalAmount=am;
        try{
            int t=(int)balance/(int)withdrawalAmount;
            System.out.println(t);
        }
        catch(ArithmeticException e){
            System.out.println("Invalid withdrawal amount");
        }
    }
}