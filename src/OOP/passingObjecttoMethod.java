package OOP;

public class passingObjecttoMethod {
    public static class car{
        int seats;
        String name;
        double length;
        String type;
        int torque;

        void print(){
            System.out.print(seats+" "+name+" "+length+" "+type+" "+torque);
        }
    }
    static void main(String[] args) {
//        userdefineDatatye.Student s = new userdefineDatatye.Student();        // koi or class use kr skte hai is mei

        car c = new car();
        c.length = 3.99;
        c.name = "Kia sonet";
        c.seats = 5;
        c.torque = 178;
        c.type = "SUV";

        change(c);
        System.out.println(c.seats);

        c.print();
    }
    public static void  change(car c){ // pass by refrence
        c.seats = 4;
    }
}
