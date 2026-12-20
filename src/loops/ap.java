package loops;

import java.util.Scanner;

public class ap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter nth number: ");
        int x = sc.nextInt();

//        for (int i =2;i<=3*x-1;i+=3){
//            System.out.print(i+" ");
//        }

        int a = 2, d =3;
        for (int i=1;i<=x;i++){
            System.out.print(a+" ");
            a+=d;
        }
    }
}
