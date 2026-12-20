package BINARY_TREE;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Collections;

public class zigzag {
    public static ArrayList<Integer> zigzagTraversal(node root){
    Queue<pair> q = new LinkedList<>();
    ArrayList<Integer> ans = new ArrayList<>();
    if (root == null) return ans;
    q.add(new pair(root, 0));
    while (!q.isEmpty()) {
        int size = q.size();
        ArrayList<Integer> temp = new ArrayList<>();

        int level = q.peek().level;

        for (int i = 0; i < size; i++) {

            pair front = q.remove();

            temp.add(front.N.val);

            if (front.N.left != null)
                q.add(new pair(front.N.left, front.level + 1));

            if (front.N.right != null)
                q.add(new pair(front.N.right, front.level + 1));
        }
        if (level % 2 != 0)
            Collections.reverse(temp);

        ans.addAll(temp);
    }
    return ans;
    }
    static void main(String[] args) {
        node a = new node(1);
        a.left = new node(2);
        a.right = new node(3);
        a.left.left = new node(4);
        a.left.right = new node(5);
        a.right.left = new node(6);
        a.right.right = new node(7);

        ArrayList<Integer> ans = zigzagTraversal(a);
        for (int ele : ans){
            System.out.print(ele+" ");
        }
    }
}
