package Queues;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class reverse {
    public static void reverseQueue(Queue<Integer> q){
        Stack<Integer> st = new Stack<>();
        while (!q.isEmpty()){
            st.add(q.remove());
        }
        while (!st.empty()){
            q.add(st.pop());
        }
    }

    public static void reverseParticularpos(Queue<Integer> q,int pos){
        int n = q.size();
        Stack<Integer> st = new Stack<>();
        int i=0;
        while (i<pos){
            st.add(q.remove());
            i++;
        }
        while (!st.empty()){
            q.add(st.pop());
        }
        for (int j = 0; j <n-pos; j++){
            q.add(q.remove());
        }
    }
    static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);

//        reverseQueue(q);
//        System.out.println(q);

        reverseParticularpos(q,3);
        System.out.println(q);
    }
}
