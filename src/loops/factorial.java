package loops;

import java.util.Scanner;

public class factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter nth number: ");
        double x = sc.nextDouble();

        int fact =1;
        for (int i=1;i<=x;i++){
            fact*=i;
        }
        System.out.println("factorial of "+x+"th term is : "+fact);
    }
}
