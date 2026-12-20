package loops;

import java.util.Scanner;

public class primeorcomposite {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int x = sc.nextInt();

        boolean is_prime = true;
        for (int i=2;i<=Math.sqrt(x);i++){
            if (x%i==0){
                is_prime = false;
                break;
            }
        }
        if (x==1) {
            System.out.println("Neither prime nor composite");
        }
            else if (is_prime==true){
                System.out.println("Prime number");
            }
            else{
                System.out.println("Composite number");
            }
    }
}
