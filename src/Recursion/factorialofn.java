package Recursion;

import java.util.Scanner;

public class factorialofn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double x = sc.nextDouble();

        for (int i=1;i<=x;i++){
            System.out.println("The factorial of "+i+" is "+factorial(i));
        }

    }
    public static double factorial(double x){

        if (x==0 || x==1) return 1;
        else return x*factorial(x-1);
    }
}
