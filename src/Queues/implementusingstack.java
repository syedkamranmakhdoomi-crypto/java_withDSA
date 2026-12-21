package Queues;

import java.util.Stack;

class Myqueue{
    Stack<Integer> st = new Stack<>();
    Stack<Integer> helper = new Stack<>();

//    void push(int val){         // o(1)
//        st.push(val);
//    }
//
//    int pop(){              // stack ka bottom element remove kro
//        while (st.size()>1){                    // o(n) ->time and space
//            helper.push(st.pop());
//        }
//        int front = st.pop();
//        while (!helper.empty()){
//            st.push(helper.pop());
//        }
//        return front;
//    }
//
//    int peek(){                             // o(n) ->time and space
//        while (st.size()>1){
//            helper.push(st.pop());
//        }
//        int front = st.peek();
//        while (!helper.empty()){
//            st.push(helper.pop());
//        }
//        return front;
//    }

    void push(int x){                     //  o(n)
        while (st.size()>0){
            helper.push(st.pop());
        }
        st.push(x);
        while (helper.size()>0){
            st.push(helper.pop());
        }
    }

    int pop(){                      // o(1)
        return st.pop();
    }
    int peek(){                     // o(1)
        return st.peek();
    }
}
public class implementusingstack {
    static void main(String[] args) {
        Myqueue q = new Myqueue();
        q.push(10);
        q.push(20);
        q.push(30);

        System.out.println(q.pop());
        System.out.println(q.peek());
    }
}
