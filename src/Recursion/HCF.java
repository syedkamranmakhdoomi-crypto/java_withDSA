package Recursion;

import java.util.Scanner;

public class HCF {
    public static int hcf(int x,int y){
        if (x==0) return y;
        return hcf(y%x,x);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();

//        for (int i =Math.min(x,y);i>0;i--){
//            if (x%i==0 && y%i==0){
//                System.out.println("The highest common factor is :"+i);
//                break;
//            }
//        }

        System.out.println(hcf(x,y));
    }
}
