package session1;
//Primenumber java program

import java.util.Scanner;

class Prime{
    public static void main(String[] args){
        Scanner vscan=new Scanner(System.in);
        System.out.println("Helllo PPL, enter your number:");
        int num= vscan.nextInt();
        vscan.nextLine();
        if (isPrime(num)) {
         System.out.println(num + " is prime.");  
        }else{
        System.out.println(num + " is not a prime.");
        }
        vscan.close();
    }
    public static boolean isPrime(int num){
        if(num==2){
                return true;
        }
        for(int i=2;i<=num/2;i++){
            if(num%i==0){
                return false;
            }
        }
        return true;
    }
    
}