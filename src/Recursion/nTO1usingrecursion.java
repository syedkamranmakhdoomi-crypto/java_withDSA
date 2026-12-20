package Recursion;

import java.util.Scanner;

public class nTO1usingrecursion {
    static int n;
    public static void main(String[] args) {
//        oneton(1,5);    // 1st method

        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
//        oneton(1);    // 2nd method

        oneton(n);

   }
   // 1st method
//    public static void oneton(int i,int n){
//        if (i>n) return;
//        System.out.println(i);
//        oneton(i+1,n);
//    }

    // 2nd method
//    public static void oneton(int i){
//        if (i>n) return;
//        System.out.println(i);
//        oneton(i+1);
//    }

    public static void oneton(int n){
        if (n==0) return;
        oneton(n-1);
        System.out.print(n+" ");
    }
}
