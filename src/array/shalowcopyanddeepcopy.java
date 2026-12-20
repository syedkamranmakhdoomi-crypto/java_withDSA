package array;

import java.util.Arrays;

public class shalowcopyanddeepcopy {
    public static void main(String[] args) {
        int [] arr = {12,45,3,7};
        int [] x = arr;  // shallow copy--> x is shalow copy of arr
        x[0] = 100;
        System.out.println(arr[0]);

        int [] deep = Arrays.copyOf(arr,arr.length);  // deep copy
        deep[0] = 45;
        System.out.println(arr[0]);
    }
}
