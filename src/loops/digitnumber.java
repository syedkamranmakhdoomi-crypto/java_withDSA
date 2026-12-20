package loops;

import java.util.Scanner;

public class digitnumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter nth number: ");
        int x = sc.nextInt();

        if (x==0) x=1;
        int count =0;

        while (x != 0) {
           x/=10;
           count++;
        }
        System.out.println("digit is : " + count);
    }
}
