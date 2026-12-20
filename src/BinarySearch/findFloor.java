package BinarySearch;

public class findFloor {
    // FLOOR--> given number se small and max hona chahiye array me
    public static void main(String[] args) {
        int []arr = {1,2,8,10,10,12,19};
        int x = 13;   // array me nhii hona chahiye
        System.out.println(floor(arr,x));
    }
    public static int floor(int []arr,int x){
        int low =0, high = arr.length-1;
        int ans = -1;
        while (low<=high){
            int mid = (low+high)/2;
            if (arr[mid]>x) high = mid-1;
            else{
                ans = arr[mid];
                low = mid+1;
            }
        }
        return ans;
    }
}

