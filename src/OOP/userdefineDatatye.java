package OOP;

import java.util.Scanner;

public class userdefineDatatye {
    public static class Student{    // khudka ek data type bna liya.
        String name;
        int roll;
        double cgpa;

        void print(){   // for print--> ek barr me sab ho jayega
            System.out.println(name+" "+roll+" "+cgpa);
        }

    }
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student s = new Student();      // declaration
        s.name = "Kamran";
//        s.roll = 43;

        s.roll = sc.nextInt();              // taking input
        System.out.println(s.roll);

        s.cgpa = 7.8;

        Student s1 = new Student();     // declaration
        s1.name = "Makhdoomi";
        s1.roll = 54;
        s1.cgpa = 8.9;

        s.cgpa = 9.5;       // update

        System.out.println(s.name);
        System.out.println(s1.name);
        System.out.println(s.cgpa);


        s.print();
        s1.print();
    }
}
