package sorting;


import java.util.Arrays;

public class twosum {
    public static void main(String[] args) {
        int []arr = {4,7,2,8,4};
        Arrays.sort(arr);

        int target = 9;
        int i=0;
        int j = arr.length-1;
        while (i<j) {
            if (arr[i] + arr[j] == target) {
                System.out.print(arr[i]+" "+arr[j]);
                break;
            } else if (arr[i] + arr[j] < target) {
                i++;
            } else if (arr[i]+arr[j]>target){
                j--;
            }
        }
    }
}
