package pattern_printing;

import java.util.Scanner;

public class flippedtriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the row: ");
        double x = sc.nextDouble();

        for (int i=1;i<=x;i++){
            for (int j=1;j<=x-i+1;j++) {
//                System.out.print("* ");
                System.out.print((char)(96+j));
            }
            System.out.println();
        }
    }
}
