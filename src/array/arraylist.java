package array;

import java.util.ArrayList;
import java.util.Collections;

public class arraylist {
    // just like vector
    public static void main(String[] args){
        ArrayList<Integer> arr = new ArrayList<>();

        arr.add(25);   // piche se add ho rha h
        arr.add(21);
        arr.add(15);
        arr.add(19);

        System.out.print(arr.get(2));   // access ele use "GET" with index()
        System.out.println();
        arr.set(3,50);     //  arr[3] = 50
        System.out.print(arr);

        System.out.println();

        int n = arr.size();
        for (int i=0;i<n;i++){
            System.out.print(arr.get(i)+" ");
        }
        System.out.println();

        for (int ele : arr){
            System.out.print(ele+" ");
        }

        arr.add(78);  // Add last me
        arr.add(2,89);    // add particular index
        arr.remove(arr.size()-1);

        System.out.println();

        Collections.reverse(arr);    // reverse array
        System.out.print(arr);
        System.out.println();
        // reverse array
        int i=0,j=arr.size()-1;
        while (i<j){
            int temp = arr.get(i);
            arr.set(i,arr.get(j));
            arr.set(j,temp);
            i++; j--;
        }
        for (int ele : arr){
            System.out.print(ele+" ");
        }
    }
}
