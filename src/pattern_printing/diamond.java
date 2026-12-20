package pattern_printing;

import java.util.Scanner;

public class diamond {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the row: ");
        int x = sc.nextInt();

        for (int i=1;i<=x;i++){
            for (int j=1;j<=x-i;j++){
                System.out.print("  ");
            }
            for (int j=1;j<=i;j++){
                System.out.print("* ");
            }
            for (int j=1;j<i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int i=1;i<=x;i++){
            for (int j=1;j<=i;j++){
                System.out.print("  ");
            }
            for (int j=1;j<=x-i;j++){
                System.out.print("* ");
            }
            for (int j=1;j<x-i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
