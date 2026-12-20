package linked_list;
import java.util.ArrayList;
import java.util.Arrays;

class node{         // user defined data type
    int val;
    node next;

    node(int val){
        this.val = val;
    }
}
class linkedlist{
    node head;
    node tail;
    int size;

    linkedlist(){
        head = tail = null;
    }

    // ADD FRONT ELEMENT
    void addhead(int val){
        node temp = new node(val);
        if (head == null) head = tail = temp;
        else {
            temp.next = head;
            head = temp;
        }
        size++;
    }

    // ADD BACK ELEMENT
    void addtail(int val){
        node temp = new node(val);
        if (tail == null) head = tail = temp;
        else {
            tail.next = temp;
            tail = temp;
        }
        size++;
    }

    // DELETE AT HEAD
    void deletehead(){
        if (head == null) System.out.println("Empty linked list");
        head = head.next;
        if (head == null) tail = null;     // EK NODE KE LIYE CASE
        size--;
    }

    // DELETE AT TAILS
    void deletetail(){
        node temp = head;
        if (tail == null) System.out.println("linked list empty");
        while (temp.next.next != null){
            temp = temp.next;
        }
        temp.next = null;
        temp = head;
        size--;
    }

    // DELETE AT SPECIFIC INDEX
    void delete(int idx){
        node temp = head;
        if (idx == 1) {
            deletehead();
            return;
        }
        else if (idx == size) {
            deletetail();
            return;
        }
        else {
            int i =1;
            while (i < idx -1){
                temp = temp.next;
                i++;
            }
            temp.next = temp.next.next;
        }
    }

    //  SEARCH ELEMRNT IN LINKED LIST
    int search(int data){
        if (head == null) return -1;
        node temp = head;
        int idx = 1;
        while (temp.next !=null){
            if (temp.val == data){
                return idx;
            }
            temp = temp.next;
            idx++;
        }
        return -1;
    }

    //  INSERT AT PARTICULAR INDEX
    void insert(int idx,int data){
        node temp = head;
        if (idx < 0 || idx >size){
            System.out.println("invalid index ");
            return;
        }
        if (idx == 1) {
            addhead(data);
        }
        else if (idx == size){
            addtail(data);
        }
        else {
            int i = 1;
            while (i < idx - 1) {
                temp = temp.next;
                i++;
            }
            node t = new node(data);
            t.next = temp.next;
            temp.next = t;
            size++;
        }
    }

    // GET ELEMENT AT SPECIFIC ELEMENT
    int get(int idx){
        node temp = head;
        int i = 1;
        while (i<idx){
            temp = temp.next;
            i++;
        }
        return temp.val;
    }

    // PRINT LINKED LIST
    void display(){
        node temp = head;
        while (temp != null){
            System.out.print(temp.val+" -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }



//     DELETE IN A SINGLY DELETE NODE
    void deleteval(node target){
        target.val = target.next.val;
        target.next = target.next.next;
    }


    // MIDDLE OF LINKED
    node getmid(node t){
        node temp = t;
        int size = 0;
        while (temp.next != null){
            temp = temp.next;
            size++;
        }
        temp = t;     // reset temp --> q ki temp ka value null pe aa gya tha
        for (int i=1;i<=(size)/2;i++){
            temp = temp.next;
        }
        return temp;
    }

//    2nd method
//    int getmid(node head){
//        node slow = head;
//        node fast = head;
//        while (fast!=null && fast.next!=null){
//            slow = slow.next;
//            fast = fast.next.next;
//        }
//        return slow.val;
//    }


    // delete middle ll
    void deletemid(node head){
        node slow = head;
        node fast = head;
        node prev = null;
        while (fast.next!=null && fast.next.next!=null){
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        prev.next = slow.next;
        prev = slow;
    }

    int getkthelementfromend(node head,int k){
        node slow = head;
        node fast = head;
        for (int i=1;i<=k;i++){          // fast ko "4th" step aage krdo
            if (fast==null) return -1;
            fast =  fast.next;
        }
        while (fast!=null){
            slow = slow.next;
            fast = fast.next;
        }
        return slow.val;
    }

    void deletekthfromend(node head,int k){
        node slow = head;
        node fast = head;
        for(int i=1;i<=k ;i++){
            if (fast==null) return;
            fast = fast.next;
        }
        while (fast.next!=null){
            slow = slow.next;
            fast = fast.next;
        }
        slow.next = slow.next.next;
    }


    int intersection(node h1, node h2){
        node t1 = h1;
        node t2 = h2;
        int sz1 = 0;
        while (t1!=null){
            t1 = t1.next;
            sz1++;
        }
        t1 = h1;            // reset temp1 value
        int sz2 = 0;
        while (t2!=null){
            t2 = t2.next;
            sz2++;
        }
        t2 = h2;            // reset temp2 value
        if (sz1 > sz2){
            for (int i=1;i<=(sz1-sz2);i++){
                t1 = t1.next;
            }
        }
        else {
            for (int i=1;i<=(sz2-sz1);i++){
                t2 = t2.next;
            }
        }
        while (t1 != t2){
            t1 = t1.next;
            t2 = t2.next;
        }
        return t1.val;
    }

    void swapnode(node head,int k){
        node slow = head;
        node fast = head;
        for (int i=1;i<=k;i++){
            fast = fast.next;
        }
        while (fast!=null){
            slow = slow.next;
            fast = fast.next;
        }
        fast = head;        // fast ko reset kiya q ki first k element chahiye tha
        for (int i=1;i<=k-1;i++){
            fast = fast.next;
        }
        int temp = slow.val;
        slow.val = fast.val;;
        fast.val = temp;
    }

    boolean detectloop(node head){
        node slow = head;
        node fast = head;
        while (fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
            if (fast == slow) return true;
        }
        return false;
    }

    int firstnodeincycle(node head){
        node slow = head;
        node fast = head;
        while (fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
            if (fast == slow) break;
        }
        node b = head;
        while (b != slow){
            b = b.next;
            slow = slow.next;
        }
        return b.val;
    }

    node removedup(node head){
        node i = head;
        node j = head;
        while (j!=null){
            if (i.val == j.val){
                j = j.next;
            }
            else {
                i.next = j;
                i = j;
            }
        }
        i.next = j;
        return head;
    }

    node removedup2(node head){
        node dummy = new node(-1);
        node t = dummy;
        node i = head;
        while (i!=null){
            if (i.next==null || i.val != i.next.val){
                t.next = i;
                t = i;
                i = i.next;
            }
            else {
                node j = i.next;
                while (j!=null && j.val == i.val){
                    j = j.next;
                }
                i = j;
            }
        }
        t.next = i;
        return dummy.next;
    }

    node rotate(node head,int k){

        int n = length(head);
        k %=n;
        if (k == 0) return head;

        node slow = head;
        node fast = head;
        for (int i=1;i<=k+1;i++){
            fast = fast.next;
        }
        while (fast!=null){
            slow = slow.next;
            fast = fast.next;
        }
        node a = slow.next;
        slow.next = null;
        node tail = a;
        while (tail.next !=null){
            tail = tail.next;
        }
        tail.next = head;
        return a;
    }
    public static int length(node head){
        int len = 0;
        node temp = head;
        while (temp!=null){
            temp = temp.next;
            len++;
        }
        return len;
    }


    node merge(node h1,node h2){
        node i = h1;
        node j = h2;
        node dummy = new node(-1);
        node k = dummy;
        while (i!=null && j!=null){
            if (i.val <= j.val){
                k.next = i;
                i = i.next;
            }
            else {
                k.next = j;
                j = j.next;
            }
            k = k.next;
        }
        if (i==null){
            k.next = j;
        }
        else {
            k.next = i;
        }
        return dummy.next;
    }

    node merge_sort(node head){
        if (head.next==null) return head;
        node slow = head;
        node fast = head;
        while (fast.next!=null && fast.next.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        node head2 = slow.next;
        slow.next = null;
        head = merge_sort(head);
        head2 = merge_sort(head2);
        return merge(head,head2);
    }

    node partition(node head,int k){
        node d1 = new node(-1);
        node d2 = new node(-1);
        node t1 = d1;
        node t2 = d2;
        node t = head;
        while (t!=null){
            if (t.val < k){
                t1.next = t;
                t1 = t1.next;
            }
            else {
                t2.next = t;
                t2 = t2.next;
            }
            t = t.next;
        }
        t1.next = d2.next;
        t2.next = null;
        return d1.next;
    }

    // M1
//    node reverse(node head){
//        node temp = head;
//        ArrayList<node> arr = new ArrayList<>();
//        while (temp!=null){   // add node in arraylist
//            arr.add(temp);
//            temp = temp.next;
//        }
//        int n = arr.size();
//        for (int i=n;i>=1;i--){
//            arr.get(n).next = arr.get(n-1);
//        }
//        arr.get(0).next = null;
//        return arr.get(n-1);
//    }
//    M2 - > 3 pointer
//    node reverse(node head){
//        node prev = null;
//        node curr = head;
//        node forw = null;
//        while (curr!=null){
//            forw = curr.next;
//            curr.next = prev;
//            prev = curr;
//            curr = forw;
//        }
//        return prev;
//    }

    // using recursion
    node reverse(node head){
        if (head == null || head.next == null) return head;
        node a = head.next;
        head.next = null;
        node b = reverse(a);
        a.next = head;
        return b;
    }

    // PALINDROM
    // M1 ->USING ARRAYLIST
//    boolean isplaindrome(node head){
//        ArrayList<Integer> arr = new ArrayList<>();
//        node temp = head;
//        while (temp !=null){
//            arr.add(temp.val);
//            temp = temp.next;
//        }
//        int i =0 , j = arr.size()-1;
//        while (i<j){
//            if (!arr.get(i).equals(arr.get(j))){
//                return false;
//            }
//            i++; j--;
//        }
//        return true;
//    }

    boolean isplaindrome(node head){
        node slow = head;
        node fast = head;
        while (fast.next!=null && fast.next.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        node head2 = slow.next;
        slow.next = null;
        head2 = reverse(head2);

        node i = head;
        node j = head2;
        while (j!=null){
            if (i.val != j.val){
                return false;
            }
            i = i.next;
            j = j.next;
        }
        return  true;
    }
}
public class linkedlistdatastructure {

    public static void print(node head) {
        node temp = head;
        while (temp != null) {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }
        System.out.print("null");
    }

    static void main(String[] args) {
        linkedlist ll = new linkedlist();
//        ll.addhead(50);
//        ll.addhead(45);
//        ll.addhead(32);
//        ll.addhead(56);
//
//        ll.addtail(10);
//        ll.addtail(98);
//        ll.addtail(25);
//        ll.addtail(35);

//        ll.display();

//        System.out.println();
//        ll.deletehead();
//        ll.display();

//        System.out.println();
//        ll.deletetail();
//        ll.display();

//        System.out.println("The size of linked list is : "+ll.size);

//        System.out.println("Element found, index is : "+ll.search(59));

//        ll.insert(3,100);
//        ll.display();

//        ll.delete(2);
//        ll.display();

//        System.out.println(ll.get(3));


        node t = new node(10);
        t.next = new node(20);
        t.next.next = new node(30);
        t.next.next.next = new node(40);
        t.next.next.next.next = new node(70);
        t.next.next.next.next.next = new node(80);
        t.next.next.next.next.next.next = new node(90);
//        System.out.println(ll.getmid(t));

//        ll.deletemid(t);
//        print(t);
//        System.out.println();

//        System.out.println(ll.getkthelementfromend(t,4));

//        ll.deletekthfromend(t,2);
//        print(t);


//        node z = new node(50);
//        z.next = new node(60);
//        z.next.next = new node(70);
//        z.next.next = t.next.next.next.next;            // link two node
//        z.next.next.next = new node(80);
//        z.next.next.next.next = new node(90);
//        System.out.println(ll.intersection(z,t));


//        ll.swapnode(t,2);
//        print(t);



        node a = new node(10);
        a.next = new node(20);
        a.next.next = new node(30);
        a.next.next.next = new node(40);
        a.next.next.next.next = new node(50);
        a.next.next.next.next.next = new node(60);
        a.next.next.next.next.next = a.next.next;
//        System.out.println(ll.detectloop(a));


//        System.out.println(ll.firstnodeincycle(a));


        node z = new node(1);
        z.next = new node(1);
        z.next.next = new node(1);
        z.next.next.next = new node(2);
        z.next.next.next.next = new node(2);
        z.next.next.next.next.next = new node(3);
        z.next.next.next.next.next.next = new node(4);
        z.next.next.next.next.next.next.next = new node(4);
        z.next.next.next.next.next.next.next.next = new node(4);
        z.next.next.next.next.next.next.next.next.next = new node(4);
//        ll.removedup(z);
//        print(z);


//        ll.removedup2(z);

//        ll.rotate(t,3);


        node x = new node(10);
        x.next = new node(20);
        x.next.next = new node(30);
        node y = new node(20);
        y.next = new node(50);

       ll.merge(x,y);

       ll.merge_sort(a);


    }
}
