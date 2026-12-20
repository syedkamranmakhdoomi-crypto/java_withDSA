package OOP;
class Student{
    String name;
    private int rno;
    double cgpa;
    public void print(){        // getter
        System.out.println(name+" "+rno+" "+cgpa);   // print rno --> class ke andar acces kr skte hai
        // if private print --> also not access
    }


    int getrno(){   // getter
        return rno;
    }
    void getrno(int x){     // stter
        rno = x;
    }
}

public class privatekeyword {
    static void main(String[] args) {
        Student s1 = new Student();
        s1.cgpa = 8.9;
        s1.name = "Kammy";
//        s1.rno = 76;   // give error --> bcz private also not print and not change

        s1.print();


        s1.getrno(45);
        System.out.println(s1.getrno());

    }
}
