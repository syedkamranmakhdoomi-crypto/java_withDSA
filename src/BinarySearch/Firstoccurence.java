package BinarySearch;

public class Firstoccurence {
    public static void main(String[] args) {
        int []arr = {1,1,2,2,2,3,4,5,5,5,6,7,8,11};
        int target = 5;
        System.out.println(occurence(arr,target));
    }
    public static int occurence(int []arr, int target){
        int i =0, j =arr.length-1;
        int idx =-1;
        while (i<=j){
            int mid = (i+j)/2;
            if (arr[mid]>target) j = mid-1;
            else if (arr[mid]<target) i = mid+1;
            else {
                idx = mid;
                j = mid-1;
            }
        }
        return idx;
    }
}
