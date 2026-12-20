package array2d;

import java.util.Scanner;

public class multiplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the row: ");
        int x = sc.nextInt();
        System.out.print("Enter the column: ");
        int y = sc.nextInt();
        int [][]arr = new int[x][y];

        for (int i=0;i<arr.length;i++){
            for (int j=0;j<arr[0].length;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.print("Enter the row: ");
        int x1 = sc.nextInt();
        System.out.print("Enter the column: ");
        int y1 = sc.nextInt();
        int [][] brr = new int[x1][y1];

        for (int i = 0; i< brr.length; i++){
            for (int j = 0; j< brr[0].length; j++){
                brr[i][j] = sc.nextInt();
            }
        }
        int [][]crr = new int[x][y1];
        for (int i=0;i<arr.length;i++){
            for (int j=0;j< brr.length;j++){
                for (int k =0;k<x;k++){
                    crr[i][j] +=(arr[i][k]+brr[k][j]);
                }
            }
        }
        for (int i =0;i< crr.length;i++){
            for (int j=0;j< crr.length;j++){
                System.out.print(crr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
