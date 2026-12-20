package basic_java;

import java.util.Scanner;

public class volumeofsphere {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radii : ");
        double radii = sc.nextDouble();

        System.out.println("volume of sphere is : "+4/3*(radii*3));
    }
}
