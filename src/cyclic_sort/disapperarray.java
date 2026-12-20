package cyclic_sort;

import java.util.ArrayList;

public class disapperarray {
    static void main(String[] args) {
        int[] arr = {4,4,4,4,4,4};
        System.out.println(disapper(arr));
    }
    public static ArrayList<Integer> disapper(int[] arr){
        ArrayList<Integer> ans = new ArrayList<>();
        int n = arr.length;
        int i= 0;
        while (i<n){
            int rightidx = arr[i] - 1;
            if (arr[i] == i+1 || arr[rightidx] == arr[i]) i++;
            else {
                swap(arr,i,rightidx);
            }
        }
        for (i=0;i < arr.length;i++){
            if (arr[i] != i+1) ans.add(arr[i+1]);
        }
        return ans;
    }
    public static void swap(int[] arr,int i,int idx){
        int temp = arr[i];
        arr[i] = arr[idx];
        arr[idx] = temp;
    }
}
