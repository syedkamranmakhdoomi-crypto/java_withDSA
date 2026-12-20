package Recursion;

public class globalVariable {
    static int x = 10;   // GLOABAL VARAIABLE
    public static void main(String[] args) {
        System.out.println(x);
        fun();
        System.out.println(x);
        int x = 30;
        System.out.println(x);
    }
    public static void fun(){
        x = 20;
    }
}
