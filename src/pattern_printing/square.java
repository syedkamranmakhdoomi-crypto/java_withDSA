package pattern_printing;

import java.util.Scanner;

public class square {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the row: ");
        double x = sc.nextDouble();
        System.out.print("Enter the column: ");
        double y = sc.nextDouble();

        for (int i=1;i<=x;i++){
            for (int j=1;j<=y;j++){
//                System.out.print("*");
//                System.out.print(j);
//                System.out.print((char)(64+j));
//                System.out.print((char)(96+j));

//                System.out.print(i);
//                System.out.print((char)(64+i));
                System.out.print((char)(96+i));
            }
            System.out.println();
        }
    }
}
