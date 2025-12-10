package session1;

import java.util.Scanner;

public class right_angle_triangle {
     public static void rightAngledTriangle(int n){
            for(int i=0;i<n;i++){
                for(int j=0;j<=i;j++){
                    System.out.print("* ");
                }
                System.out.println();
            }

        }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of rows you want in your Right angled Triangle");
            int n=sc.nextInt();
            rightAngledTriangle(n);
            sc.close();
    }
    
}
