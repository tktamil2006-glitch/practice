package java_basic.day_8.task.set1;

import java.util.Scanner;

public class multi_table {
    public static void main(String[] args) {
        Scanner sc =new  Scanner(System.in);
        int n=sc.nextInt();
        for (int i =0;i<11;i++){
            System.out.println(n+" * "+i+" = "+n*i);
        }
    }
}
