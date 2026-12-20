package Queues;

import java.util.LinkedList;
import java.util.Queue;

public class circulargame {
    public static int findwinner(int n ,int k){
        Queue<Integer> q = new LinkedList<>();
        for (int i=1;i<=n;i++){
            q.add(i);
        }
        while (q.size()>1){
            for (int i=1;i<=k-1;i++){
                q.add(q.remove());
            }
            q.remove();
        }
        return q.peek();
    }
    static void main(String[] args) {
        System.out.println(findwinner(11,4));
    }
}