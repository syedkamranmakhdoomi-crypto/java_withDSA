package array;

public class mergesort {
    public static void main(String[] args) {
        int []arr = {2,5,6,9,20};
        int []brr = {1,3,4,5,7,8};

        int []c = new int[arr.length+brr.length];
        for (int ele : c) System.out.print(ele+" ");
        System.out.println();
        merge(arr,brr,c);
        for (int ele:c) System.out.print(ele+" ");
        System.out.println();

    }
    public static void merge(int []arr , int []brr , int []c){
        int i =0 , j = 0, k=0;
        while (i<arr.length && j<brr.length){
            if (arr[i]<brr[j]){
                c[k++] = arr[i++];
            }
            else {
                c[k++] = brr[j++];
            }
        }
        if (i==arr.length){
            while (j<brr.length){
                    c[k++] = brr[i++];
            }
        }
        else {
            while (i<arr.length){
                c[k++] = arr[i++];
            }
        }
    }
}
