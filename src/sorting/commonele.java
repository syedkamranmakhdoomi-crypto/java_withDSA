package sorting;

import java.util.ArrayList;
import java.util.Arrays;

public class commonele {
    public static void main(String[] args) {
        int []a = {3,1,2,1,1,4,5,5};
        int []b = {6,1,1,4,4,2,8};

        Arrays.sort(a);
        Arrays.sort(b);

        int i =0 , j= 0;
        ArrayList<Integer> ans = new ArrayList<>();
        while (i<a.length && j<b.length){
            if (a[i]==b[j]){
                ans.add(a[i]);
                i++;
                j++;
            }
            else if (a[i]<b[j]) i++;
            else j++;
        }
        for (int ele : ans){
            System.out.print(ele+" ");
        }
    }
}
