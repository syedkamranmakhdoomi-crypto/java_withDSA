package sorting;

import java.text.DecimalFormat;

public class reversesort {
    public static void print(int []arr){
        for (int i=0;i< arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        int []arr = {1,2,3,4,5};
        print(arr);
        System.out.println();

        for (int i=0;i< arr.length-1;i++){
            boolean DecSort = true;
            for (int j=0;j< arr.length-1-i;j++){
                if (arr[j]<arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    DecSort = false;
                }
            }
            if (DecSort) break;
        }
        print(arr);
    }
}
