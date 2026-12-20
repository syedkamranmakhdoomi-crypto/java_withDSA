package array2d;

import java.util.Scanner;

public class pascaltriangle {
    public static int factorial(int x){
        int fact =1;
        for (int i=1;i<=x;i++){
            fact*=i;
        }
        return fact;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();

        for (int i=0;i<=x;i++){
            for (int j=0;j<=x-i+1;j++){
                System.out.print("  ");
            }
            for (int j=0;j<=i;j++){
                System.out.print(factorial(i)/(factorial(j)*factorial(i-j))+"   ");
            }
            System.out.println();
        }
    }
}
