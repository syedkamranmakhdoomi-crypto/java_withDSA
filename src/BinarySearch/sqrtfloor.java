package BinarySearch;

public class sqrtfloor {
    public static void main(String[] args) {
        int n = 16;
        System.out.println(squareroot(n));


//        System.out.println(sqrt(n));
    }
//    public static int sqrt(int n){
//        int root =0;
//        for (int i=1;i<=n;i++){
//            if (i*i>n) break;
//            root= i;
//        }
//        return root;
//    }

    public static long squareroot(int n){
        long low =0, high = n;
        while (low<=high){
            long mid = (low+high)/2;
            if (mid*mid==n) return mid;
            else if (mid*mid>n) high = mid-1;
            else low = mid+1;
        }
        return 0;
    }
}
