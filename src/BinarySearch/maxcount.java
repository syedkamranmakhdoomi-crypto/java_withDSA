package BinarySearch;

public class maxcount {
    public static void main(String[] args) {
        int []arr = {-1,-2,1,2,3,4};
        System.out.println(countmax(arr));
    }
    public static int countmax(int []arr){
        int low =0,high = arr.length-1;
        int negativeidx = -1;
        int positiveidx = -1;
        while (low<=high){
            int mid = (low+high)/2;
            if (arr[mid]<0) {
                negativeidx = mid;
                low = mid+1;
            }

            else if (arr[mid]>0) {
                positiveidx = mid;
                high = mid -1;
            }
        }
        return Math.max(negativeidx,positiveidx);
    }
}
