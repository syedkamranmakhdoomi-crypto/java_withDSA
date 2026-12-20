package Recursion;

import java.util.Scanner;

public class aRaisedtoB {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        double a = sc.nextDouble();
        System.out.print("Enter the power: ");
        double b = sc.nextDouble();

        System.out.println(power(a,b));

        // FOR LOOPS METHOD
//        int ans =1;
//        for (int i=1;i<=b;i++){
//            ans*=a;
//        }
//        System.out.println(ans);
    }
    public static double power(double a,double b){
       if (b==0) return 1;
//       else return a*power(a,b-1);

       double call = power(a,b/2);
       if (b%2==0) return call*call;
       else return a*call*call;
    }
}
