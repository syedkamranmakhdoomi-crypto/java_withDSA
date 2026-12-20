package Recursion;

public class basic {
    public static void main(String[] args) {
        kamran(1);
    }
    public static void kamran(int n){
        if (n==5) return;   // LOOP BREAK
        System.out.println("kamran");
//        kamran();  // INFINITE LOOP

        kamran(n+1);
    }
}
