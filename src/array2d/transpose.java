package array2d;

import java.util.Scanner;

public class transpose {     // n x n matrix
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the row: ");
        int x = sc.nextInt();
        System.out.print("Enter the column: ");
        int y = sc.nextInt();
        int [][]arr = new int[x][y];

        for (int i=0;i<arr.length;i++){
            for (int j=0;j<arr[0].length;j++){
                System.out.print("Enter the element of index is "+i+" "+j+" :");
                arr[i][j] = sc.nextInt();
            }
        }
//        for (int i=0;i<arr.length;i++){
//            for (int j=0;j<arr[0].length;j++){
//                System.out.print(arr[j][i]+" ");
//            }
//            System.out.println();
//        }

        // 2nd method
        for (int i=0;i<arr.length;i++){
            for (int j=0;j<i;j++){
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
        for (int i =0;i<arr.length;i++){
            for (int j=0;j<arr[0].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
