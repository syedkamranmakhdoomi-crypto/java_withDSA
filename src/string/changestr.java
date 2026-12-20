package string;

import java.util.Scanner;

public class changestr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();

        char ch = a.charAt(0);
        if (ch>=65 && ch<=90){
            a = a.toUpperCase();
            System.out.println(a);
        }
        else {
            a = a.toLowerCase();
            System.out.println(a);
        }

    }
}
