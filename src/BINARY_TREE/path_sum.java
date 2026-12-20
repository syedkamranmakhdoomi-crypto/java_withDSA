package BINARY_TREE;

public class path_sum {
    public static boolean haspathSum(node root,int targetSum){
        if (root==null) return false;
        if (root.left==null && root.right==null){
            if (targetSum==root.val) return true;
            else return false;
        }
        return haspathSum(root.left,targetSum-root.val) || haspathSum(root.right,targetSum-root.val);
    }
    static void main(String[] args) {
            node a = new node(5);
            a.left = new node(4);
            a.right = new node(8);
            a.left.left = new node(11);
            a.left.left.left = new node(7);
            a.left.left.right = new node(2);

            a.right.left = new node(13);
            a.right.right = new node(4);
            a.right.right.right = new node(1);

        System.out.println(haspathSum(a,22));
    }
}
