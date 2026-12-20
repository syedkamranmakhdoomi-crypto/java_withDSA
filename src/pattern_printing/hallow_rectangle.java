package pattern_printing;

import java.util.Scanner;

public class hallow_rectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the row: ");
        int x = sc.nextInt();
        System.out.print("Enter the column: ");
        int y = sc.nextInt();

        for (int i=1;i<=x;i++){
            for (int j=1;j<=y;j++){
                if (i==1 || i==x || j==1 || j==y){
                    System.out.print("* ");
                }
                else System.out.print("  ");
            }
            System.out.println();
        }
    }
}
