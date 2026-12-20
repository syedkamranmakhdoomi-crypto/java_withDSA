package sorting;

public class Decselectionsort {
    public static void print(int []arr){
        for (int i=0;i< arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        int []arr = {5,-2,6,7,2,0,7,2};
        print(arr);
        System.out.println();

        for (int i=0;i< arr.length-1;i++){
            int max = Integer.MIN_VALUE;
            int max_idx = -1;
            for (int j=i;j< arr.length;j++){
                if (arr[j]>max){
                    max = arr[j];
                    max_idx = j;
                }
            }
            // swap
            int temp = arr[i];
            arr[i] = arr[max_idx];
            arr[max_idx] = temp;
        }
        print(arr);
    }
}
