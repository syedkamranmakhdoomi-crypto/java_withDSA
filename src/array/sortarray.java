package array;

import java.util.Arrays;

public class sortarray {
//    public static void print(int[] arr){
//        for (int i=0;i<arr.length;i++){
//            System.out.print(arr[i]+" ");
//        }
//    }
//    public static void main(String[] args) {
//        int [] arr = {3,6,2,8,1};
//        print(arr);
//        System.out.println();
//        Arrays.sort(arr);
//        print(arr);
//
//    }

    // 2nd method
    public static void main(String[] args) {
        int [] arr = {3,6,-8,8,1};

        for (int i=0;i<arr.length;i++){
            for (int j=i+1;j<arr.length;j++){
                if (arr[i]>arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        for (int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
