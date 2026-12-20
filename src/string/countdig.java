package string;

import java.util.Scanner;

public class countdig {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String s = Integer.toString(n);
        System.out.println(s.length());

        double x = sc.nextDouble();
        String s1 = Double.toString(x);
        System.out.println(s1.length());
    }
}
