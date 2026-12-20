package stack;

import java.util.Stack;

//// METHOD 1
//class Minstack{
//    Stack<Integer> st;
//    Stack<Integer> minst;
//
//    public Minstack(){
//        st = new Stack<>();
//        minst = new Stack<>();
//    }
//    public void push(int val){
//        st.push(val);
//        if (minst.size()==0 || val < minst.peek()) minst.push(val);
//        else minst.push(minst.peek());
//    }
//    public void pop(){
//        st.pop();
//        minst.pop();
//    }
//    public int top(){
//        return st.peek();
//    }
//    public int getmin(){
//        return minst.peek();
//    }
//}

    // METHOD 2 --> WITHOUT EXTRA SPACE
class Minstack{
    Stack<Integer> st;
    int min;

    public Minstack(){
        st = new Stack<>();
        min = Integer.MAX_VALUE;
    }
    public void push(int val){
       if (st.size()==0) min = val;
       if (val >= min) st.push(val);
       else {
           st.push(val + (val-min));        // Stack me fake value
       }
    }
    public void pop(){
        if (st.peek() >= min) st.pop();
        else {
            min = 2*min - st.peek();        // Roll back kro
            st.pop();
        }
    }
    public int top(){
        if (st.peek()<min) return min;
        else return st.peek();
    }
    public int getmin(){
        return min;
    }
}



public class min_stack {
    static void main(String[] args) {

    }
}
