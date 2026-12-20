package Recursion;

import java.util.Scanner;

public class reverseusingrecur {
    public static void reverse(int n,int r){
        if (n==0){
            System.out.println(r);
            return;
        }
        reverse(n/10,r*10+n%10);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // BASIC METHOD
//        int reverse =0;
//        while (n!=0){
//            reverse*=10;
//            int lastdigit = n%10;
//            reverse+=lastdigit;
//            n/=10;
//        }
//        System.out.println(reverse);

        reverse(n,0);
    }
}
