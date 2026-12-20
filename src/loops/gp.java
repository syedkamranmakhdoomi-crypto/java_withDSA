package loops;

import java.util.Scanner;

public class gp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter nth number: ");
        int x = sc.nextInt();

        int a =1,r=2;
        for (int i=1;i<=x;i++){
            System.out.print(a+" ");
            a*=r;
        }
    }
}
