package basic_java;

import java.util.Scanner;

public class arithmeticoperation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
       double x = sc.nextDouble();

        System.out.print("Enter second number: ");
        double y = sc.nextDouble();

        // ARITHMETIC OPERATION
        System.out.println("add "+x+y);
        System.out.println("subtraction "+(x-y));
        System.out.println("multiply "+x*y);
        System.out.println("divide "+x/y);
        System.out.println("remainder "+x%y);
        System.out.println("remainder "+x%y); // x<y == x
        System.out.println("remainder "+x%y); // x % (-y) == x%y
        System.out.println("remainder "+x%y); // (-x) % y == - (x%y)


    }
}
