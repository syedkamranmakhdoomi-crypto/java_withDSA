package pattern_printing;

import java.util.Scanner;

public class alpha_num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the row: ");
        double x = sc.nextDouble();

        for (int i=1;i<=x;i++){
            for (int j=1;j<=i;j++){
                if (i%2!=0){
                    System.out.print(j);
                }
                else System.out.print((char)(64+j));
            }
            System.out.println();
        }
    }
}
