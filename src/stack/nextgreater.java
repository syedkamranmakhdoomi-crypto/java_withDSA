package stack;

import java.util.ArrayList;
import java.util.Stack;

public class nextgreater {
//    //  TYPE 1
//    static ArrayList<Integer> nextgreaterelement(int[] arr){
//        int n = arr.length;
//        int[] nge = new int[n];
//        nge[n-1] = -1;
//        Stack<Integer> st = new Stack<>();
//        st.push(arr[n-1]);
//        for (int i=n-1;i>=0; i--){
//            while (st.size()>0 && arr[i] >= st.peek()){
//                st.pop();
//            }
//            if (st.size()==0) nge[i] = -1;
//            else nge[i] = st.peek();
//            st.push(arr[i]);
//        }
//        ArrayList<Integer> ans = new ArrayList<>(n);
//        for (int i=0;i<n;i++){
//            ans.add(nge[i]);
//        }
//        return ans;
//    }

    // TYPE 2
    static int[] nextgreaterelement(int[] arr){
        int n = arr.length;
        int[] nge = new int[n];
        Stack<Integer> st = new Stack<>();
        for (int i=n-1;i>=0 ;i--){
            st.push(arr[i]);
        }
        for (int i=n-1;i>=0; i--){
            while (st.size()>0 && arr[i] >= st.peek()){
                st.pop();
            }
            if (st.size()==0) nge[i] = -1;
            else nge[i] = st.peek();
            st.push(arr[i]);
        }
        return nge;
    }

    static void main(String[] args) {
        int[] arr = {1,8,3,5,2,1,6,4};

//        ArrayList<Integer> nge = nextgreaterelement(arr);
//        for (int ele : nge){
//            System.out.print(ele+" ");
//        }


        // TYPE 2
        int[] ans = nextgreaterelement(arr);
        for (int ele: ans){
            System.out.print(ele+" ");
        }
    }
}
