package basic_java;

import java.util.Scanner;

public class areaofcircle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the radii : ");
        float radii = sc.nextFloat();

        System.out.println("Area of circle is: "+3.14*radii*radii);
    }
}
