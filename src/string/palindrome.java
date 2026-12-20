package string;

import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        boolean palindrome = true;
        int i = 0;
        int j = s.length()-1;
        while (i<j){
            if (s.charAt(i)!=s.charAt(j)){
                palindrome = false;
            }
            i++;
            j--;
        }
        if (palindrome) System.out.println("True");
        else System.out.println("False");
    }
}
