package pattern_printing;

import java.util.Scanner;

public class starplus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the row: ");
        int x = sc.nextInt();


        int middle_term = x/2+1;
        for (int i=1;i<=x;i++){
            for (int j=1;j<=x;j++){
                if (i==middle_term || j==middle_term){
                    System.out.print("* ");
                }
                else System.out.print("  ");
            }
            System.out.println();
        }
    }
}
