package basic_java;

public class incrementanddecrement {
    public static void main(String[] args) {
        int x = 5;
        x++;
        System.out.println(x);  // x==6
        System.out.println(x++); // x ==6   pehle x print us k bdd update
        System.out.println(x);  // x ==7

        int y = 12;
        System.out.println(++y);  // y ==13   ,,, first increase print y
        System.out.println(y++);  // y ==13
        System.out.println(y);   // y ==14
    }
}
