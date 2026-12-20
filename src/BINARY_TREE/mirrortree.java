package BINARY_TREE;

public class mirrortree {
    public static void invert(node root){
        if (root==null) return;
        System.out.print(root.val+" ");
        node temp = root.left;
        root.left = root.right;
        root.right = temp;
        invert(root.left);
        invert(root.right);
    }

    // inorder invert
    public static void invertinorder(node root){
        if (root==null) return;
        invertinorder(root.left);           // or root.right
        System.out.print(root.val+" ");
        node temp = root.left;
        root.left = root.right;
        root.right = temp;
        invertinorder(root.left);           // or root.right
    }
    static void main(String[] args) {
        node a = new node(1);
        node b = new node(2);
        node c = new node(3);
        node d = new node(4);
        node e = new node(5);
        node f = new node(6);
        node g = new node(7);

        a.left = b;
        a.right = c;
        b.left = d;
        b.right = e;
        c.left = f;
        c.right = g;

        invert(a);
        System.out.println();
        invertinorder(a);
    }
}
