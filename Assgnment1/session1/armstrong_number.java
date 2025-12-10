package session1;

import java.util.Scanner;

public class armstrong_number {
            public static boolean armstrongNumber(int num){
            int temp=num;
            int temp2=num;

            double sum = 0;
            int count=0;
            while(temp>0){
                count=count+1;
                temp=temp/10;
            }
            while(num>0){
                double base=num%10;
                sum= sum + Math.pow(base, count);
                num=num/10;
            }
            if(temp2==sum){
                return true;
            }else{
                return false;
            }



        }

public static void main(String[] args) {
            Scanner sc=new java.util.Scanner(System.in);
            System.out.println("Let's check whether a number is ARMSTRONG or not...");
            System.out.println("Enter the number:");
            int armNum= sc.nextInt();
            
            if(armstrongNumber(armNum)){
                System.out.println("Your entered number is an Armstrong number");
            }else{
                System.out.println("Your entered number is not an Armstrong number");
            }
            sc.close();
}
    
}
