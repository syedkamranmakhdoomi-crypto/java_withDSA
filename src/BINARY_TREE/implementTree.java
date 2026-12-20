package BINARY_TREE;
class node{
    int val;
    node left;
    node right;

    node(int val){
        this.val = val;
    }
}
public class implementTree {
    //  DISPLAY THE TREE
    public static void display(node root){
        if (root==null) return;
        System.out.print(root.val+" ");
        display(root.left);                 // LEFT KI SARI VALUE PRINT KR DEGA
        display(root.right);                // RIGHT KI SARI VALUE PRINT KR DEGA
    }
    // SIZE OF TREE
    public static int size(node root){
        if (root==null) return 0;
        return 1 + size(root.left) + size(root.right);
    }
    // SUM OF TREE(NODE)
    public static int sum(node root){
        if (root==null) return 0;
        return root.val + sum(root.left)+ sum(root.right);
    }
    // PRODUCT OF TREE
    public static int product(node root){
        if (root==null) return 1;
        return root.val * product(root.left) * product(root.right);
    }
    // MAX VALUE
    public static int max(node root){
        if (root==null) return Integer.MIN_VALUE;
        return Math.max(root.val,Math.max(max(root.left),max(root.right)));
    }
    // MIN VALUE
    public static int min(node root){
        if (root==null) return Integer.MAX_VALUE;
        return Math.min(root.val,Math.min(min(root.left),min(root.right)));
    }
    // LEVEL OF TREE
    public static int level(node root){
        if (root==null) return 0;
        return 1 + Math.max(level(root.left),level(root.right));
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

        // PRINT TREE
        display(a);
        System.out.println();
        System.out.println(size(a));
        System.out.println(sum(a));
        System.out.println(product(a));
        System.out.println(max(a));
        System.out.println(min(a));
        System.out.println(level(a));

    }
}
