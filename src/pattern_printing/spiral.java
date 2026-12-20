package pattern_printing;

import java.util.Scanner;

public class spiral {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the row: ");
        int x = sc.nextInt();

        for (int i=1;i<=2*x-1;i++){
            for (int j=1;j<=2*x-1;j++){
                int a =i, b = j;
                if (i>x) a = 2*x-i;
                if (j>x) b = 2*x-j;
                System.out.print(Math.min(a,b)+" ");
            }
            System.out.println();
        }
    }
}
