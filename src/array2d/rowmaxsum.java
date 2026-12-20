package array2d;

import java.util.Scanner;

public class rowmaxsum {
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
        int maxsum_row = Integer.MIN_VALUE;
        int row =-1;
        for (int i=0;i<arr.length;i++){
            int sum =0;
            for (int j=0;j<arr[0].length;j++){
                sum+=arr[i][j];
            }
            if (sum>maxsum_row){
                maxsum_row = sum;
                row =i;
            }
        }
        System.out.println(row+" "+maxsum_row);
    }
}
