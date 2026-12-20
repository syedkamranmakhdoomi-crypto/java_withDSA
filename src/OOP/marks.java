package OOP;

public class marks {
    public static class Studentdata{
        String name;
        int rno;

        int[] marks;

        Studentdata(int s){
            marks = new int[s];
        }
    }
    static void main(String[] args) {
        Studentdata s1 = new Studentdata(4);
        Studentdata s2 = new Studentdata(2);

        s1.marks[0] = 89;
        s1.marks[1] = 85;
        s1.marks[2] = 82;
        s1.marks[3] = 88;

    }
}
