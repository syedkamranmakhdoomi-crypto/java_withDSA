package cyclic_sort;

public class sort {
    static void main(String[] args) {
        int[] arr = {7,6,5,4,3,2,1};
        int n = arr.length;
        sorting(arr,n);
        for (int ele:arr){
            System.out.print(ele+" ");
        }
    }
    public static void sorting(int[] arr,int n){
        int i = 0;
        while (i < n){
            if (arr[i]==i) i++;
            else{
                int idx = arr[i];
                int temp = arr[idx];
                arr[idx] = arr[i];
                arr[i] = temp;
            }
        }
    }
}
