package array2d;

import java.util.Scanner;

public class sumofele {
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
        System.out.println();
        int sum =0;
        for (int i=0;i<arr.length;i++){
            for (int j=0;j<arr[0].length;j++){
                sum+=arr[i][j];
            }
        }
        System.out.println("The sum of element is: "+sum);
    }
}
