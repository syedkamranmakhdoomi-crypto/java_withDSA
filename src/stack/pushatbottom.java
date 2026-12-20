package stack;

import java.util.Stack;

public class pushatbottom {
    static void pushbottom(Stack<Integer> st , int ele){
        if (st.size() == 0){
            st.push(ele);
            return;
        }
        int top = st.pop();
        pushbottom(st,ele);
        st.push(top);

    }

    static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10);    // bottom
        st.push(40);
        st.push(-2);
        st.push(30);
        st.push(80);    // top
        int ele = 50;

        pushbottom(st,ele);
    }
}
