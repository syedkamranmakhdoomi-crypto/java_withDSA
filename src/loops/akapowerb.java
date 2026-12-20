package loops;

import java.util.Scanner;

public class akapowerb {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        double x = sc.nextDouble();
        System.out.print("Enter the power: ");
        double y = sc.nextDouble();

//        System.out.println(Math.pow(x,y));

        int pow=1;
        for (int i=1;i<=y;i++){
                pow*=x;
        }
        System.out.println(x+" raised to power "+y+" is "+pow);
    }
}
