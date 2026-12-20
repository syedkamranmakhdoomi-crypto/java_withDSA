package loops;

import java.util.Scanner;

public class reversenumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter nth number: ");
        int x = sc.nextInt();

        int reverse=0;
        int pow = 10;
        while (x!=0){
            int lastdigit = (x%10);
            reverse = reverse*pow+lastdigit;
            x/=10;
        }
        System.out.println("Reverse of digit number is :"+reverse);


    }
}
