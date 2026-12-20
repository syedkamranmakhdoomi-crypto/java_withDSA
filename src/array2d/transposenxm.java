package array2d;

import java.util.Scanner;

public class transposenxm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the row: ");
        int x = sc.nextInt();
        System.out.print("Enter the column: ");
        int y = sc.nextInt();
        int [][]arr = new int[x][y];
        int col = arr[0].length;
        int row = arr.length;
        int [][]brr = new int[y][x];

        for (int i=0;i<arr.length;i++){
            for (int j=0;j<arr[0].length;j++){
                System.out.print("Enter the element of index is "+i+" "+j+" :");
                arr[i][j] = sc.nextInt();
            }
        }
        for (int i=0;i<brr.length;i++){
            for (int j=0;j<brr[0].length;j++){
                brr[i][j] = arr[j][i];
            }
        }
        for (int i =0;i<brr.length;i++){
            for (int j=0;j<brr[0].length;j++){
                System.out.print(brr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
