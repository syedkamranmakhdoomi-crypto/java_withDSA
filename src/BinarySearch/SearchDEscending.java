package BinarySearch;

public class SearchDEscending {
    public static void main(String[] args) {
        int []arr = {100,91,87,76,66,52,43,35,29,13,5};
        int target = 29;
        System.out.println(searchdes(arr,target));
    }
    public static boolean searchdes(int []arr, int target){
        int low =0, high = arr.length-1;
        while (low<=high){
            int mid = (low+high)/2;
            if (arr[mid]>target) low = mid+1;
            else if (arr[mid]<target) high = mid-1;
            else return true;
        }
        return false;
    }
}
