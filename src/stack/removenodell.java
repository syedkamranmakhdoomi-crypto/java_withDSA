package stack;

import java.util.Stack;

class node{
    int data;
    node next;

    node(int val){
        this.data = val;
    }
}

public class removenodell {
    public static node removenode(node head){
        Stack<node> st = new Stack<>();
        node temp = head;
        while (temp!=null){
            while (st.size()>0 &&st.peek().data < temp.data) {
                st.pop();
            }
            st.push(temp);
            temp = temp.next;
        }
        while (st.size()>0){
            node top = st.pop();
            top.next = temp;
            temp = top;
        }
        return temp;
    }
    static void main(String[] args) {
        node x = new node(7);
        x.next = new node(5);
        x.next.next = new node(2);
        x.next.next.next = new node(13);
        x.next.next.next.next = new node(3);
        x.next.next.next.next.next = new node(8);
        x.next.next.next.next.next.next = new node(1);

        node z = removenode(x);
        while (z!=null){
            System.out.println(z.data);
            z = z.next;
        }
    }
}
