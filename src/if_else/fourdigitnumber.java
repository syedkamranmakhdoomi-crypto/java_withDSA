package if_else;

import java.util.Scanner;

public class fourdigitnumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int x = sc.nextInt();

        if (x>999 && x<10000) System.out.println("4 digit number");
        else System.out.println("not 4 digit number");

    }
}
