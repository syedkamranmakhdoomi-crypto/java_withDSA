package Recursion;

public class towerofhanio {
    static void main(String[] args) {
        hanio(3,'A','B','C');
    }
    public static void hanio(int n,char source,char helper,char destination){
        if (n==0) return;
        // n-1 disk from A to B via C
        hanio(n-1,source,destination,helper);
        // Larget disk from A to C
        System.out.println(source+"->"+destination);
        //n-1 disk from B to C via C
        hanio(n-1,helper,destination,source);
    }
}
