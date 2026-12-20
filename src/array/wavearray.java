package array;

import java.util.Arrays;

public class wavearray {
    public static void main(String[] args) {
        int []arr = {10,9,8,7,4,2};
        Arrays.sort(arr);

        for (int i=0;i<arr.length-1;i+=2){
            int temp = arr[i];
            arr[i] = arr[i+1];
            arr[i+1] = temp;
        }
        for (int ele : arr){
            System.out.print(ele+" ");
        }
    }
}
