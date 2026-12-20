package BINARY_TREE;

import java.util.ArrayList;

public class traversal {
    public static void preorder(node root){
        if (root==null) return;
        System.out.print(root.val+" ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void inorder(node root){
        if (root==null) return;
        inorder(root.left);
        System.out.print(root.val+" ");
        inorder(root.right);
    }

    public static void postorder(node root){
        if (root==null) return;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.val+" ");
    }
    static void main(String[] args) {
        // CREATED NODE
        node a = new node(3);
        node b = new node(4);
        node c = new node(2);
        node d = new node(-1);
        node e = new node(1);
        node f = new node(6);
        node g = new node(9);

        // CONNECTION
        a.left = b;
        a.right = c;
        b.left = d;
        b.right = e;
        c.left = f;
        c.right = g;

//        preorder(a);
//        System.out.println();
//        inorder(a);
//        System.out.println();
//        postorder(a);

        ArrayList<Integer> ans = pre(a);
        for (int ele : ans){
            System.out.print(ele+" ");
        }
    }


    // USING HELP OF ARRAYLIST
    public static ArrayList<Integer> pre(node root){
        ArrayList<Integer> ans = new ArrayList<>();
        dfs(root,ans);
        return ans;
    }
    // helper function
    public static void dfs(node root, ArrayList<Integer> ans){
        if (root==null) return;
        ans.add(root.val);
        dfs(root.left,ans);
        dfs(root.right,ans);
    }
}
