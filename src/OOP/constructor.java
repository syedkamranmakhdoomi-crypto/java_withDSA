package OOP;

public class constructor {
    public static class car{
        int seats;
        String name;
        double length;

//        car(){          // manually assign krna ho ... "method overloading" bolte hai
//
//        }


        car(int x,String s, double d){              // default constructor
            seats = x;
            name = s;
            length = d;
        }
        void print(){
            System.out.println(seats+" "+name+" "+length);
        }
    }
    static void main(String[] args) {
        car c1 = new car(5,"Kia sonet",3.99);
        c1.print();
        car c2 = new car(4,"lord alto",3.75);
        c2.print();

//        car c3 = new car();
//        c3.name = "honda";   // give error bcz normal se nhii is ke liye "car(){}" bnana hoga.
    }
}
