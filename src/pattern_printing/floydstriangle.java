package pattern_printing;

import java.util.Scanner;

public class floydstriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the row: ");
        int x = sc.nextInt();

        int a = 1;
        for (int i=1;i<=x;i++){
            for (int j=1;j<=i;j++){
                System.out.print(a+" ");
                a++;
            }
            System.out.println();
        }


    }
}
