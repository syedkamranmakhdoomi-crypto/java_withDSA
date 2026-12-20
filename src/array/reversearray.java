package array;

public class reversearray {
    public static void main(String[] args) {
        int []arr = {13,2,34,42,5,6,12,98};

        int i = 0;
        int j = arr.length-1;
        while (i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        for (int k = 0; k <arr.length; k++){
            System.out.print(arr[k]+" ");
        }
    }
}
