package Recursion;

public class searchusin_rec {
    public static void main(String[] args) {
        int[] arr = {3,6,8,9,5,45,6};
        int ele = 49;
        System.out.println(search(arr,ele,0));
    }
    public static boolean search(int []arr,int ele,int idx){
        if (idx == arr.length) return false;
        if (ele == arr[idx]) return true;
        return search(arr, ele, idx + 1);
    }
}
