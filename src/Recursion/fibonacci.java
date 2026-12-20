package Recursion;

import java.util.Scanner;

public class fibonacci {
//    public static void fibo(int n){
//        int a =0 , b =1;
//        if (n==0) System.out.print(0);
//        if (n!=0) System.out.print(a+" "+b+" ");
//        for (int i =2;i<=n;i++){
//            int c = b+a;
//            a = b;
//            b = c;
//            System.out.print(c+" ");
//        }
//    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
//        fibo(n);


        // 2nd MEthod
        System.out.print(fibon(n));
    }
    public static int fibon(int n){
        if (n<=1) return n;
        return fibon(n-1)+fibon(n-2);
    }
}
