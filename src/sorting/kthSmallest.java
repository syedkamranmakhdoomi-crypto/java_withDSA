package sorting;

public class kthSmallest {
    public static int kthsmallest(int []arr , int k){
        return arr[k-1];
    }
    public static void main(String[] args) {
        int []arr = {4,7,2,9,24,7};
        int k = 3;

        for (int i=0;i< k;i++){
            int min = Integer.MAX_VALUE;
            int min_idx = -1;
            for (int j=i;j< arr.length;j++){
                if (arr[j]<min){
                    min = arr[j];
                    min_idx = j;
                }
            }
            // swap
            int temp = arr[i];
            arr[i] = arr[min_idx];
            arr[min_idx] = temp;
        }
        System.out.println(kthsmallest(arr,k));
    }
}
