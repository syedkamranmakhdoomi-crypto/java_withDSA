package if_else;

import java.util.Scanner;

public class divisiblebyanynumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int x = sc.nextInt();
        System.out.print("Enter divisible number: ");
        int y = sc.nextInt();

        if(x%y==0){
            System.out.println(x +" is divisible by "+y);
        }
        else  System.out.println(x +" is not divisible by "+y);
    }
}
