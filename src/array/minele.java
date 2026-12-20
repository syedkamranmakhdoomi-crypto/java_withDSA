package array;

import java.util.Scanner;

public class minele {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the array size: ");
        int n = sc.nextInt();
        int []marks = new int[n];
        int min = Integer.MAX_VALUE;

        for (int i=0;i<marks.length;i++){
            System.out.print("enter the array: ");
            marks[i] = sc.nextInt();
        }

        for (int i=0;i<marks.length;i++){
            if (marks[i]<=min){
                min = marks[i];
            }
        }
        System.out.println("The min element is :"+min);
    }
}
