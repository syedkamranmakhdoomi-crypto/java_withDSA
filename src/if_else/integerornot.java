package if_else;

import java.util.Scanner;

public class integerornot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        double x = sc.nextDouble();

        int y = (int) x;
        if (x-y>0) System.out.println("not integer");
        else System.out.println("integer");

    }
}
