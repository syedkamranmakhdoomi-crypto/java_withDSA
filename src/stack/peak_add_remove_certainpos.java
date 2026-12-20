package stack;

import java.util.Stack;

public class peak_add_remove_certainpos {

    // PEAK VALUE FIND AT SPECIFIC INDEX
    static void peak(Stack<Integer> s , int k){
        Stack<Integer> s2 = new Stack<>();
        while (s.size() > k+1){
            s2.push(s.pop());
        }
        System.out.println(s.peek());       // peak value at specific index

        while (s2.size() > 0){          // original stack remain
            s.push(s2.pop());
        }
    }

    // ADD ELEMENT AT SPECIFIC INDEX
    static void add(Stack<Integer> s , int k){
        Stack<Integer> s2 = new Stack<>();
        while (s.size() > k+1){
            s2.push(s.pop());
        }
        s.push(12);                 // add element at specific index

        while (s2.size() > 0){          // original stack remain
            s.push(s2.pop());
        }
    }

    static void remove(Stack<Integer> s , int k){
        Stack<Integer> s2 = new Stack<>();
        while (s.size() > k+1){
            s2.push(s.pop());
        }
        s.pop();                 // delete  element at specific index

        while (s2.size() > 0){          // original stack remain
            s.push(s2.pop());
        }
    }


    // PRINT STACK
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

        peak(st,2);
        add(st,2);
        traverse(st);
        remove(st,2);
        System.out.println();
        traverse(st);

    }
}
