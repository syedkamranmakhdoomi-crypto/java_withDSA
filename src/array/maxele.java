package array;

import java.util.Scanner;

public class maxele {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the array size: ");
        int n = sc.nextInt();
        int []marks = new int[n];
        int max = Integer.MIN_VALUE;

        for (int i=0;i<marks.length;i++){
            System.out.print("enter the array: ");
            marks[i] = sc.nextInt();
        }

        for (int i=0;i<marks.length;i++){
            if (marks[i]>=max){
                max = marks[i];
            }
        }
        System.out.println("The max element is :"+max);
    }
}
