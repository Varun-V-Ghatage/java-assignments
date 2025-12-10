package session1;

import java.util.Scanner;

public class recerse_string {
    public static void main(String[] args) {
        Scanner vscan=new Scanner(System.in);
        System.out.println("Enter a String you want to reverse:");
        String str = vscan.nextLine();
        reverseString(str);
        vscan.close();
    }
    public static void reverseString(String str){
        System.out.println("String :"+str);
        String rev="";
        for(int i=str.length()-1;i>=0;i--){
            rev =rev+ str.charAt(i);
        }
        System.out.println("The reversed form of '"+str+"' is '"+rev+"'.'");
    }
    
}
