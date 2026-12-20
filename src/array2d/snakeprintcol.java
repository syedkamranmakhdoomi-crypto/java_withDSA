package array2d;

import java.util.Scanner;

public class snakeprintcol {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter row: ");
        int x = sc.nextInt();
        System.out.print("Enter column: ");
        int y = sc.nextInt();

        int [][]arr = new int[x][y];
        for (int i=0;i<arr.length;i++){
            for (int j=0;j<arr[0].length;j++){
                arr[i][j] = sc.nextInt();
            }
        }

    }
}
