package Queues;

import java.util.LinkedList;
import java.util.Queue;

public class At_anyPosition {
    public static void AtaddanyPos(Queue<Integer> q , int pos,int ele){
        int n = q.size();
        for (int i=1;i<=pos;i++){
            q.add(q.remove());
        }
        q.add(ele);
        for (int i=1;i<=n-pos;i++){
            q.add(q.remove());
        }
    }

    public static int AtPeek(Queue<Integer> q,int pos){
        int n = q.size();
        for (int i=1;i<=pos-1;i++){
            q.add(q.remove());
        }
        int peek = q.peek();
        for (int i=1;i<=n-pos+1;i++){
            q.add(q.remove());
        }
        return peek;
    }

    static void Atremove(Queue<Integer> q,int pos){
        int n= q.size();
        for (int i=1;i<pos;i++){
            q.add(q.remove());
        }
        System.out.println(q.remove());
        for (int i=1;i<=n-pos+1;i++){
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

        AtaddanyPos(q,2,60);
        System.out.println(q);
        System.out.println(AtPeek(q,4));
        System.out.println(q);
        Atremove(q,3);
        System.out.println(q);


    }
}
