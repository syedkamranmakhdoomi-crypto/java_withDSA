package loops;

import java.util.Scanner;

public class specialseries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter nth number: ");
        int n = sc.nextInt();

        int a =1;
        for (int i=1;i<=n;i++){
            if (i%2==0){
                System.out.print(n+" ");
                n-=1;
            }
            else{
                System.out.print(a+" ");
                a++;
            }
        }
    }
}
