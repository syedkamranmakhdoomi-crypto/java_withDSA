package string;

import java.util.Scanner;

public class inttostr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
//        String s = "";  // empty str
//        s+=n;

        String s = Integer.toString(n);
        System.out.println(s);
    }
}
