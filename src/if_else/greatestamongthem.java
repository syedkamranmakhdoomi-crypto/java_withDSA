package if_else;

import java.util.Scanner;

public class greatestamongthem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter 1st number: ");
        int x = sc.nextInt();
        System.out.print("Enter 2nd number: ");
        int y = sc.nextInt();
        System.out.print("Enter 3rd number: ");
        int z = sc.nextInt();

        if (x>y){
            if (x>z){
                System.out.println(x+" is greatest among them ");
            }
            else System.out.println(z+" is greatest among them ");
        }
        else {
            if (y>z){
                System.out.println(y+" is greatest among them ");
            }
            else System.out.println(z+" is greatest among them ");
        }
    }
}
