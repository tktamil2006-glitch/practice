y77public class throwthrows {
    public static void main(String[] args) {
        check(26);
    }
    static void check(int age){
        if (age<18){
            throw new ArithmeticException("Access denied  ");
        }
        else{
            System.out.println("acess granted");
        }
    }
}
