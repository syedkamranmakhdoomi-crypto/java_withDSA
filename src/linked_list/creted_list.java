package linked_list;



public class creted_list {
//    // display using recursion
//    public static void display(node head){
//        node temp = head;
//        if (head == null) return;
//        System.out.print(temp.val+" ");
//        display(temp.next);
//    }

//    // display reverse using recursion
//    public static void display(node head){
//        node temp = head;
//        if (head == null) return;
//        display(temp.next);
//        System.out.print(temp.val+" ");
//    }

    // PRINT FUNCTION
    public static void print(node head) {
        node temp = head;
        while (temp != null) {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }
        System.out.print("null");
    }


    // particular element get at specific index
    public static void get(int idx, node head) {
        if (idx < 0) System.out.println("Invalid index");
        else {
            node temp = head;
            int i = 1;
            while (i<idx){
                temp = temp.next;
                i++;
            }
            System.out.print(temp.val);
        }
    }

    static void main(String[] args) {

        // CREATED LINKED LIST
        node a = new node(10);
        node b = new node(12);
        node c = new node(14);
        node d = new node(16);
        node e = new node(18);

        // CONNECTOR
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;

//        // CALL PRINT FUNCTION --> IN THE HEAD == A NODE , BCZ IT IS FIRST NODE
//        print(a);
//        System.out.println();
//        display(a);


        get(3,a);

    }
}
