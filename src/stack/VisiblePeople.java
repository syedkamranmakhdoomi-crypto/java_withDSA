package stack;

import java.util.Stack;

public class VisiblePeople {
    public static int[] canseepeople(int[] arr){
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[n];
        ans[n-1] = 0;
        st.push(ans[n-1]);
        for (int i=n-2;i>=0;i--){
            int count =0;
            while (st.size()>0 && st.peek()<=arr[i]){
                count++;
                st.pop();
            }
            if (st.size()>0) count++;           // VERY IMPORTANT LINE
            ans[i] = count;
            st.push(arr[i]);
        }
        return ans;
    }
    static void main(String[] args) {
        int[] arr = {10,6,8,5,11,9};
        int[] ans = canseepeople(arr);
        for (int ele : ans){
            System.out.print(ele+" ");
        }
    }
}
