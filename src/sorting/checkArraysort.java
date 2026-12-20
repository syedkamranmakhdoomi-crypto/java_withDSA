package sorting;

public class checkArraysort {
    public static boolean sort(int []arr){
        boolean sorting = true;
        for (int i=0;i< arr.length-1;i++){
                if (arr[i]>=arr[i+1]){
                    sorting = false;
                    break;
                }

        }
        if (sorting) return true;
        else return false;
    }
    public static void main(String[] args) {
        int []arr = {0,1,2,3,4,5,6,7,8,9};
        System.out.println(sort(arr));
    }
}
