package basic_java;

import java.util.Scanner;

public class datatype {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number: ");
        double x = sc.nextDouble();
        System.out.println("enter second number: ");
        double y = sc.nextDouble();
        System.out.println(x/y);

        double z = 5/2;
        System.out.println(z);  // ans == 2
        System.out.println(5.0/2);  // ans == 2.5
        System.out.println(5/2.0); // ans == 2.5
    }
}
