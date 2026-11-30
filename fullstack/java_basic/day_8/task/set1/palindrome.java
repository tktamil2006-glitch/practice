package java_basic.day_8.task.set1;

import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int t=n;
        int nd=0;
        while(n>0){
            nd=(nd*10)+n%10;
            n/=10;
        }
        if(nd==t){
            System.out.println("palindrome number");
        }
        else{
            System.out.println("not palindrome number");
        }
    }
    
}
