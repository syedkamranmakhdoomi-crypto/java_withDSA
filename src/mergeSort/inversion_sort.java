package mergeSort;

public class inversion_sort {
    static int count;           // global variable
    static void main(String[] args) {
        int[] arr = {2, 4, 1, 3, 5};
        System.out.println(inversioncount(arr));

        // method 1
//        int n = arr.length;
//        System.out.println(Inversion(arr,n));
//
    }
//
//    public static int Inversion(int[] arr,int n) {          // TIME ERROR--> N^2
//        int count = 0;
//        for (int i=0;i<n;i++){
//            for (int j= i+1;j<n;j++){
//                if (arr[i]>arr[j]) count++;
//            }
//        }
//        return count;
//    }




    // METHOD 2--> BEST

    public static void mergeShort(int[] arr){
        int n = arr.length;
        if (n==1) return;
        int[] a = new int[n/2];
        int[] b = new int[n-n/2];
        int idx=0;

        for (int i=0;i< a.length;i++){
            a[i] = arr[idx++];
        }
        for (int i=0;i< b.length;i++){
            b[i] = arr[idx++];
        }
        mergeShort(a);
        mergeShort(b);

        merge(a,b,arr);
    }

    public static void merge(int[] a,int[] b,int[] c){
        int i=0,j=0,k=0;
        while (i< a.length && j< b.length){
            if (a[i]<=b[j]) c[k++] = a[i++];
            else{
                count+=(a.length-i);                // ye line important hai
                c[k++] = b[j++];
            }
        }
        while (i< a.length) c[k++] = a[i++];
        while (j< b.length) c[k++] = b[j++];
    }


    public static int inversioncount(int[] arr){
        count = 0;
        mergeShort(arr);
        return count;
    }
}
