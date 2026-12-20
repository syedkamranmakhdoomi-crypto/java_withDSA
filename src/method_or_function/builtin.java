package method_or_function;

import java.util.Scanner;

public class builtin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(Math.sqrt(25));
        System.out.println(Math.PI);
        System.out.println(Math.cbrt(100));
        System.out.println(Math.abs(-89));
        System.out.println(Math.floor(6.8));
        System.out.println(Math.floor(-7.5));
        System.out.println(Math.max(2,Math.max(3,1)));
        System.out.println(Math.max(Math.max(3,7),Math.max(6,9)));
    }
}
