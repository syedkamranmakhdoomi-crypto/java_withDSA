package array2d;

import java.util.Scanner;

public class minele_outofmaxelerow {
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

        int maxeleinrow = Integer.MIN_VALUE;
        for (int i =0;i<arr.length;i++){
            int max = Integer.MIN_VALUE;
            for (int j=0;j<arr[0].length;j++){
                if (max<arr[i][j]){
                    max = arr[i][j];
                }
            }
            if (max>maxeleinrow){
                maxeleinrow = max;
            }
        }
        System.out.println(maxeleinrow);
    }
}
