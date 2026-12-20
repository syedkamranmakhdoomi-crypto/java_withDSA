package array;

import java.util.Arrays;

public class twosum {
    public static void main(String[] args) {
        int arr[] = {6,5,3,4,2,1};
        int target = 16;
        boolean ans = false;
//        int idx_i = 0;
//        int idx_j = 0;
//        for (int i=0;i<arr.length;i++){
//            for (int j=i+1;j<arr.length;j++){
//                if (arr[i]+arr[j]==target){
//                   ans = true;
//                   idx_i = arr[i];
//                   idx_j = arr[j];
//                }
//            }
//        }
//        if (ans)  System.out.println("found target sum "+idx_i+" "+idx_j);
//        else System.out.println("not found target sum");

        // 2nd method--> best method
        int i=0;
        int j = arr.length-1;
        Arrays.stream(arr).sorted();
        while (i<j){
            if (arr[i]+arr[j]<target){
                i++;
            }
            else if (arr[i]+arr[j]>target){
                j--;
            }
            else {
                if (arr[i]+arr[j]==target) {
                    System.out.println(arr[i]+" "+arr[j]);
                    break;
                }
                else System.out.println("not sum found");
            }
        }
    }
}
