package BINARY_TREE;

public class identical {
    public static boolean isidentical(node root1,node root2){
        if (root1==null && root2==null) return true;
        if (root1==null || root2==null) return false;
        if (root1.val!= root2.val) return false;
        return isidentical(root1.left,root2.left) && isidentical(root1.right,root2.right);

    }
    static void main(String[] args) {
        node root = new node(1);
        root.left = new node(2);
        root.right = new node(3);
        root.left.left = new node(4);
        root.left.right = new node(5);
        root.right.left = new node(6);


        node root2 = new node(1);
        root2.left = new node(2);
        root2.right = new node(3);
        root2.left.left = new node(4);
        root2.left.right = new node(5);
        root2.right.left = new node(6);

        System.out.println(isidentical(root,root2));
    }
}
