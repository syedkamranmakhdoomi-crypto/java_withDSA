package array2d;

import java.util.ArrayList;
import java.util.Scanner;

public class spirally {
    public static void main(String[] args) {
        ArrayList<Integer> ans = new ArrayList<>();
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
        int first_row = 0;
        int last_col = arr.length-1;

        int first_col = 0;
        int last_row = arr.length-1;

        while (first_row<=last_row && first_col<=last_col){
            // RIGHT
            for (int j = first_col;j<=last_col;j++){
                ans.add(arr[first_row][j]);
            }
            first_row++;
            if (first_row>last_row || first_col>last_col){
                break;
            }
            // DOWN
            for (int i = first_col;i<=last_col;i++){
                ans.add(arr[i][last_col]);
            }
            last_col--;
            // LEFT
            for (int j = last_col;j>=first_col;j--){
                ans.add(arr[last_row][j]);
            }
            last_row--;
            // UP
            for (int i = last_row; i>=first_row; i--){
                ans.add(arr[i][first_col]);
            }
            first_row++;
        }
        System.out.println(ans+" ");
    }
}
