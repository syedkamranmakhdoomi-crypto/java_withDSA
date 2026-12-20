package loops;

import java.util.Scanner;

public class sumofdigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter nth number: ");
        int x = sc.nextInt();
        if (x<0) x =-x;
        int sum =0;
        while (x!=0){
            int lastdigit = x%10;
            sum+=lastdigit;
            x/=10;
        }
        System.out.println("Sum of digit is : "+sum);
    }
}
