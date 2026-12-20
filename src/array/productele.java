package array;

import java.util.Scanner;

public class productele {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the array size: ");
        int n = sc.nextInt();
        int[] marks = new int[n];
        int product =1;

        for (int i = 0; i < marks.length; i++) {
            System.out.print("enter the array: ");
            marks[i] = sc.nextInt();
        }

        for (int i = 0; i < marks.length; i++) {
            product*=marks[i];
        }
        System.out.println("The product of element is :"+product);
    }
}
