package stack;

import java.util.Stack;

public class basic {

    static void main(String[] args) {
        Stack<String> st = new Stack<>();
        st.push("Kamran");
        st.push("Makhdoomi");
        st.push("Syed");
        st.push("Afridi");
        st.push("khan");

        System.out.println(st.peek());
        System.out.println(st.size());
        System.out.println(st);             // A.S- - > O(N)
        st.pop();
        System.out.println(st.pop());   // it return the top element and then remove it


    }
}
