package Queues;

import java.util.LinkedList;
import java.util.Queue;

public class traversal {
    static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);

        int sz = q.size();
        for (int i=1;i<=q.size();i++){
           System.out.print(q.peek()+" ");
           q.add(q.remove());
        }
    }
}
