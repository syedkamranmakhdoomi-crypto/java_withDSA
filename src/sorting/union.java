package sorting;

import java.util.ArrayList;
import java.util.Arrays;

public class union {
    public static void main(String[] args) {
        int []a = {3,6,1,7,4,9,2};
        int []b = {2,3,5,7,1,9};

        Arrays.sort(a);
        Arrays.sort(b);

        ArrayList<Integer> ans = new ArrayList<>();
        int i=0, j = 0;
        while (i< a.length || j< b.length){
            if ((a[i]==a[j])){
                ans.add(a[i]);
                i++;
                j++;
            }
            else if (a[i]<b[j]){
                ans.add(a[i]);
                i++;
            }
            else {
                ans.add(b[j]);
                j++;
            }
        }
        for (int ele : ans){
            System.out.print(ele+" ");
        }
    }
}
