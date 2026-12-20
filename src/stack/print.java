package stack;

import java.util.Stack;

public class print {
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

        traverse(st);

    }
}
