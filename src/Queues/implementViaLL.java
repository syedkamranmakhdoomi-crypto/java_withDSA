package Queues;
class node{
    int data;
    node next;

    node(int data){
        this.data = data;
    }
}
class MyQueue{
    node head;
    node tail;
    int size;

    void add(int val) {
        node temp = new node(val);
        if (size==0) head = tail = temp;
        else {
            tail.next = temp;
            tail = temp;
        }
        size++;
    }

    int remove(){
        if (size==0){
            System.out.println("Queue is Empty");
            return -1;
        }
        int front = head.data;
        head = head.next;
        size--;
        return front;
    }

    int peek(){
        if (size==0){
            System.out.println("Queue is Empty");
            return -1;
        }
        return head.data;
    }

    void display(){
        node temp = head;
        while (temp!=null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
    }

}
public class implementViaLL {
    static void main(String[] args) {
        MyQueue q = new MyQueue();
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
        q.display();
        q.remove();
        System.out.println();
        System.out.println(q.remove());
        System.out.println(q.peek());
    }
}
