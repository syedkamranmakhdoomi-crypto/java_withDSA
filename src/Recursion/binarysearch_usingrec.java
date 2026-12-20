package Recursion;

public class binarysearch_usingrec {
    public static void main(String[] args) {
        int[] arr  = {-1,0,3,5,9,12};
        int target = 5;
        int low = 0 , high = arr.length-1;
        System.out.println(helper(arr,target,low,high));
    }
    public static int helper(int []arr, int target, int low, int high){
        if (low>high) return -1;
        int mid = low + (high-low)/2;
        if (arr[mid]==target) return mid;
        else if (arr[mid]>target) return helper(arr,target,low,mid-1);
        else return helper(arr,target,mid+1,high);
    }
}
