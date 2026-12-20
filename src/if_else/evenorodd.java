package if_else;

import java.util.Scanner;

public class evenorodd {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int x = sc.nextInt();

        if(x==0){
            System.out.println("Neither even nor odd");
        }
        else if(x%2==0){
            System.out.println("Even number!");
        }
        else System.out.println("Odd!");
    }
}
