package BinarySearch;

public class basic {
    // SORTED SEARCH SPACE
    // OPTIMISED ... TIME COMPLEXITY == LOGN , NLOGN

    public static void main(String[] args) {
        int []arr = {-76,-4,9,28,47,49,510,615,9911,99999};
        int target = 5107;

        System.out.println(search(arr,target));
    }
    public static boolean search(int []arr,int target){
        int left =0, right = arr.length-1;

        while (left<= right){
            int mid = (left+right)/2;
            if (arr[mid]>target) right = mid-1;
            else if (arr[mid]<target) left = mid+1;
            else return true;
        }
        return false;
    }
}
