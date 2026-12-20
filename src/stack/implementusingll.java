package stack;

class Mystack{
    node head;
    int len;

    int peek(){
        if (head == null){
            System.out.println("Stack is empty!");
            return -1;
        }
        return head.data;
    }

    int pop() throws Exception{
//        if (head == null) {
//            System.out.println("Stack is empty!");
//            return -1;
//        }
        if (head == null){
            throw new Exception("Stack underflow Error");
        }
        int x = head.data;
        head = head.next;
        len--;
        return x;
    }

    void push(int val){
        node newnodw = new node(val);
        if (len == 0) head = newnodw;
        else {
            newnodw.next = head;
        }
        head = newnodw;
        len++;
    }

    int Size(){
        return len;
    }
    void print(){
        node temp = head;
        while (temp!=null){
            System.out.println(temp.data);
            temp = temp.next;
        }
        System.out.println();
    }
}
public class implementusingll {
    static void main(String[] args) throws Exception {
        Mystack st = new Mystack();
//        st.push(10); st.push(20); st.push(30); st.push(40);
//        st.print();

        System.out.println(st.pop());
//        st.print();

//        System.out.println(st.peek());
    }
}
