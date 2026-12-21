package stack;

import java.util.LinkedList;
import java.util.Queue;

class MyStack{
    Queue<Integer> q = new LinkedList<>();

    // push efficient approach
    void push(int x){           // o(1)
        q.add(x);
    }
    int pop(){              //o(n)
        for (int i=0;i<q.size()-1;i++){
            q.add(q.remove());
        }
        int top = q.remove();
        return top;
    }
    int peek(){                 // 0(n)
        for (int i=0;i<q.size()-1;i++){
            q.add(q.remove());
        }
        int top = q.peek();
        q.add(q.remove());
        return top;
    }

    // pop and peek efficient approach
    void push(int x){            // o(n)
        // q ke front pe add karna
        q.add(x);
        int n = q.size();
        for (int i=1;i<=n-1;i++){
            q.add(q.remove());
        }
    }
    int pop(){     //  o(1)
        return q.remove();
    }
    int peek(){        // o(1)
        return q.peek();
    }
}
public class implementusingqueue {
    static void main(String[] args) {
        MyStack st = new MyStack();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);

        System.out.println(st.pop());
        System.out.println(st.peek());
    }
}
