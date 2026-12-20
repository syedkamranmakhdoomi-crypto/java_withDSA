package pattern_printing;

import java.util.Scanner;

public class diamond2ndmethod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the row: ");
        int x = sc.nextInt();

        int nsp = x-1;
        int nst = 1;
        for (int i=1;i<=x;i++){
            for (int j=1;j<=nsp;j++){
                System.out.print("  ");
            }
            for (int j=1;j<=nst;j++){
                System.out.print("* ");
            }
            nsp--;
            nst+=2;
            System.out.println();
        }
        nsp = 1;
        nst = 2*x-3;
        for (int i=1;i<=x-1;i++){
            for (int j=1;j<=nsp;j++){
                System.out.print("  ");
            }
            for (int j=1;j<=nst;j++){
                System.out.print("* ");
            }
            nsp++;
            nst-=2;
            System.out.println();
        }
    }
}
