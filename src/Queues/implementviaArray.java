package Queues;
class circularqueue{
    int[] arr;
    int f;
    int r;
    int size;


    circularqueue(int len){
        arr = new int[len];         // size maintain
    }

    void add(int data){
        if (size== arr.length){
            System.out.println("Queue is Full");
            return;
        }
        arr[r++] = data;
        if (r== arr.length) r = 0;
        size++;
    }

    int remove(){
        if (size== arr.length){
            return -1;
        }
        int frontval = arr[f];
        f++;
        if (f== arr.length) f = 0;
        size--;
        return frontval;
    }

    int peek(){
        if (size== arr.length){
            return -1;
        }
        return arr[f];
    }

    void display(){
        if (size==0) return;
        if (f>=r){
            for (int i=f;i< arr.length;i++){        // front to end
                System.out.print(arr[i]+" ");
            }
            for (int i=0;i<r;i++){                  // start to rear-1
                System.out.print(arr[i]+" ");
            }
        }
        else {
            for (int i=f;i<r;i++){
                System.out.print(arr[i]+" ");
            }
        }
        System.out.println();
    }
}
public class implementviaArray {
    static void main(String[] args) {
        circularqueue q = new circularqueue(4);
        q.add(10);
        q.add(20);
        q.add(30);
        q.display();
        System.out.println(q.remove());
        q.display();
        q.add(40);
        q.add(50);
        q.display();


//        // when print in the form of array
//        int[] a = q.arr;
//        for (int ele : a){
//            System.out.print(ele+" ");            // output-> 50 20 30 40
//        }

    }
}
