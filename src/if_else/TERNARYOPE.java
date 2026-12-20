package if_else;

import java.util.Scanner;

public class TERNARYOPE {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();

//        System.out.println(x%2==0 ? "Even" : "ODD");

//        int z = (x>0) ? 100 : 0;
//        System.out.println(z);

        System.out.println((5>2)? ((5>3) ? 5 : 3) : ((2>3) ? 2 : 3));
    }
}
