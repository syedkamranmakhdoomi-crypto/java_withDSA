package BinarySearch;

public class SearchMountain {
    public static void main(String[] args) {
        int []arr = {-1,0,1,2,5,6,8,6,3};

        System.out.println(mountain(arr));
    }
    public static int mountain(int []arr){
        int low =1, high = arr.length-2;

        while (low<=high){
            int mid = (low+high)/2;
            if (arr[mid]>arr[mid-1] && arr[mid]>arr[mid+1]) return arr[mid];
            else if (arr[mid]<arr[mid+1]) low = mid+1;
            else high = mid-1;
        }
        return 0;
    }
}
