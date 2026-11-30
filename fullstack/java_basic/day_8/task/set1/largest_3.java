package java_basic.day_8.task.set1;

import java.util.Scanner;

public class largest_3 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n1=sc.nextInt();
        int n2= sc.nextInt();
        int n3=sc.nextInt();
        if (n1>n2&&n1>n3){
            System.out.println(n1+"is grater ");
        }
        else if (n2>n3) {
            System.out.println(n2 +"is gratest ");
        }
        else{
            System.out.println(n3+"is greatest");
        }
    }
}
