package array2d;

import java.util.Scanner;

public class searchin2dmatrix {
    public static boolean searchmatrix(int [][]arr , int target){
        // BEST METHOD
        // ASCENDING ORDER row and column
        int m = arr.length , n = arr[0].length;
        int i= 0;
        int j = n-1;
        while (i<m && j>=0){
            if (arr[i][j]>target) j--;
            else if (arr[i][j]<target) i++;
            else return  true;
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter row: ");
        int x = sc.nextInt();
        System.out.print("Enter column: ");
        int y = sc.nextInt();
        int target = sc.nextInt();

        int [][]arr = new int[x][y];
        for (int i =0;i<arr.length;i++){
            for (int j=0;j<arr[0].length;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        // TIME COMPLEXITY = NXN
//        for (int i=0;i<arr.length;i++){
//            for (int j=0;j<arr[0].length;j++){
//                if (arr[i][j]==target){
//                    System.out.print("FOUND");
//                    break;
//                }
//            }
//        }
        System.out.println(searchmatrix(arr,target));

    }
}
