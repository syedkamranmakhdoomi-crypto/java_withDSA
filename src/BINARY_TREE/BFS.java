package BINARY_TREE;

import java.util.LinkedList;
import java.util.Queue;
class pair{
    int level;
    node N;
    pair(node N,int level ){
        this.N = N;
        this.level = level;
    }
}

public class BFS {
    public static void levelorderTraversal(node root){
        Queue<node> q = new LinkedList<>();
        q.add(root);
        while (q.size()>0){
            node front = q.remove();
            System.out.print(front.val+" ");
            if (front.left!=null) q.add(front.left);
            if (front.right!=null) q.add(front.right);
        }
    }


    //LINE WISE TRAVERSAL
    //  3
    //  4 2
    // -1 1 6 9
    public static void levelorderTraversalLinewise(node root){
        Queue<pair> q = new LinkedList<>();
        int currlevel =0;
        q.add(new pair(root,0));
        while (q.size()>0){
            pair front = q.remove();
            if (front.level!=currlevel){
                currlevel++;
                System.out.println();
            }
            System.out.print(front.N.val+" ");
            if (front.N.left!=null) q.add(new pair(front.N.left,front.level+1));
            if (front.N.right!=null) q.add(new pair(front.N.right,front.level+1));
        }
    }
    static void main(String[] args) {
        node a = new node(3);
        node b = new node(4);
        node c = new node(2);
        node d = new node(-1);
        node e = new node(1);
        node f = new node(6);
        node g = new node(9);

        a.left = b;
        a.right = c;
        b.left = d;
        b.right = e;
        c.left = f;
        c.right = g;

        levelorderTraversal(a);
        System.out.println();
        levelorderTraversalLinewise(a);
    }
}
