package array;

import java.util.Scanner;

public class sumofelement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the array size: ");
        int n = sc.nextInt();
        int[] marks = new int[n];
        int sum =0;

        for (int i = 0; i < marks.length; i++) {
            System.out.print("enter the array: ");
            marks[i] = sc.nextInt();
        }

        for (int i = 0; i < marks.length; i++) {
            sum+=marks[i];
        }
        System.out.println("The sum of element is :"+sum);
    }
}
