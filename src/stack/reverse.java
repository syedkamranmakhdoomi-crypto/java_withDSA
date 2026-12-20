package stack;

import java.util.Stack;

public class reverse {
    // METHOD 1 -> BASIC
//    static void Reverse(Stack<Integer> st){
//        Stack<Integer> s2 = new Stack<>();
//        Stack<Integer> s3 = new Stack<>();
//        while (st.size() > 0){
//            s2.push(st.pop());
//        }
//        while (s2.size() > 0){
//            s3.push(s2.pop());
//        }
//        while (s3.size() > 0){
//            st.push(s3.pop());
//        }
//    }

    // METHOD 2 -> USING RECURSION
    static void Reverse(Stack<Integer> st){
        if (st.size() == 1){
            return;
        }
        int top = st.pop();
        Reverse(st);                // magic == recursion
        pushbottom(st,top);
    }
    static void pushbottom(Stack<Integer> st , int ele){
        if (st.size() == 0){
            st.push(ele);
            return;
        }
        int top = st.pop();
        pushbottom(st,ele);
        st.push(top);

    }
    static void traverse(Stack<Integer> s){
        Stack<Integer> s2 = new Stack<>();
        while (s.size() > 0){
            int top = s.pop();
            System.out.print(top+" ");
            s2.push(top);
        }
        while (s2.size() > 0){              // original stack not change
            s.push(s2.pop());
        }
    }
    static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(40);
        st.push(-2);
        st.push(30);
        st.push(80);

        Reverse(st);
        traverse(st);
    }
}
