package mergeSort;

public class merge2array {
    static void main(String[] args) {
//        int[] arr = {1,3,5,6};
//        int[] brr = {2,5,7,9,10};
//        int[] crr = new int[arr.length+ brr.length];
//        merge(arr,brr,crr);
//        for(int ele : crr){
//            System.out.print(ele+" ");
//        }
//
//    }
//    public static void merge(int[] a,int[] b,int[] c){
//        int i=0,j=0,k=0;
//        while (i <a.length && j <b.length){
//            if (a[i]<b[j]){
//                c[k] = a[i];
//                i++;
//                k++;
//            }
//            else c[k++] = b[j++];
//        }
//        while (i< a.length) c[k++] = a[i++];        // bacha hua element
//        while (j< b.length) c[k++] = b[j++];



        int[] arr  = {5,2,8,4,1,6,7,3};
        mergesort(arr);
        for(int ele:arr) System.out.print(ele+" ");
    }
    public static void mergesort(int[] arr){
        int n = arr.length;
        if (n==1) return;
        // step 1 --> create array n/2
        int[] a = new int[n/2];
        int[] b = new int[n-n/2];
        // step 2 copy-paste arr into a and b
        int idx =0;
        for (int i=0;i< a.length;i++) a[i] = arr[idx++];
        for (int i=0;i< b.length;i++) b[i] = arr[idx++];

        // step->3 magic
        mergesort(a);
        mergesort(b);

        // step 4--> merge 'a' and 'b' into arr
       merge(a,b,arr);
    }
    public static void merge(int[] a,int[] b,int[] c) {
        int i = 0, j = 0, k = 0;
        while (i < a.length && j < b.length) {
            if (a[i] < b[j]) {
                c[k++] = a[i++];
            } else c[k++] = b[j++];
        }
        while (i < a.length) c[k++] = a[i++];        // bacha hua element
        while (j < b.length) c[k++] = b[j++];
    }
}
