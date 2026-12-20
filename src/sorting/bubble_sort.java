package sorting;

public class bubble_sort {
    public static void print(int []arr){
        for (int i=0;i< arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }

    // ARRAY SORT HOTA HAI
    public static void main(String[] args) {
        int []arr = {3,5,1,4,2,0,0};
        print(arr);
        System.out.println();

//        for (int i = 0; i < arr.length-1; i++) {
//            for (int j = 0; j < arr.length - 1-i; j++) {
//                if (arr[j] > arr[j + 1]) {
//                    int temp = arr[j];
//                    arr[j] = arr[j + 1];
//                    arr[j + 1] = temp;
//                }
//            }
//        }

        // OPTIMISED
        for (int i = 0; i < arr.length-1; i++) {
            int swap =0;
            for (int j = 0; j < arr.length - 1-i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swap++;
                }
            }
            if (swap==0) break;
        }
        print(arr);
    }
}
