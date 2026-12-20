package Recursion;

import java.util.Scanner;

public class unique_path {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int [][] arr = new int[m][n];

        System.out.println(unique(m,n));
    }
    public static int unique(int m,int n){
        if (m==1 || n==1) return 1;
        else return unique(m-1,n) + unique(m,n-1);
    }
}
