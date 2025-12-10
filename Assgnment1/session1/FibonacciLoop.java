package session1;

import java.util.Scanner;

public class FibonacciLoop {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Fibonacci Series up to 15 terms:");
        int n=sc.nextInt();
        fibo(n);
        System.out.println();
        sc.close();
    }
    public static void fibo(int n) {
        int a = 0, b = 1;

        System.out.print("Fibonacci Series: " + a + " " + b);

        for (int i = 2; i < n; i++) {
            int c = a + b;
            System.out.print(" " + c);
            a = b;
            b = c;
        }
    }
}
