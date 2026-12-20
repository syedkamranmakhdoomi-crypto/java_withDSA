package Recursion;

public class printarr_usingrec {
    public static void main(String[] args) {
        int[] arr = {3, 4, 24, 6, 8};
        recPrint(arr, 0);
    }
    public static void recPrint(int []arr,int idx){
        if(idx == arr.length) return;
        recPrint(arr,idx+1);
        System.out.println(arr[idx]);
//        recPrint(arr,idx+1);
    }
}
