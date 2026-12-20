package if_else;

import java.util.Scanner;

public class absolutevalue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int x = sc.nextInt();

//        if (x<0) System.out.println(-x);
//        else System.out.println(x);

        if (x<0) x = -x;
        System.out.println(x);
    }
}
