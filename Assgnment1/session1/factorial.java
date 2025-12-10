package session1;

import java.util.Scanner;

public class factorial {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
      
            System.out.println("Factorial");
            System.out.println("Enter the number:");
            int num= sc.nextInt();
            fatorialOf(num);
    }
         public static void fatorialOf(int num){
        System.out.println("The factorial of "+ num+" is: " );
        int factorial=1;
        while(num>0){
            factorial=factorial*num;
            num--;
        }
        System.out.println(factorial);
    }
    
}
