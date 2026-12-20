package array2d;

import java.util.Scanner;

public class reverseallcol {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter row: ");
        int x = sc.nextInt();
        System.out.print("Enter column: ");
        int y = sc.nextInt();

        int[][] arr = new int[x][y];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        for (int i = arr.length-1;i>=0;i--){
            for (int j=arr[0].length-1;j>=0;j--){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
