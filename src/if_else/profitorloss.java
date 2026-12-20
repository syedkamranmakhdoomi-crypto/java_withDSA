package if_else;

import java.util.Scanner;

public class profitorloss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter profit: ");
        double profit = sc.nextDouble();
        System.out.print("Enter loss: ");
        double loss = sc.nextDouble();

        if (profit==loss) System.out.println("No profit no loss");
        else if (profit>loss) System.out.println("profit is "+(profit-loss));
        else System.out.println("loss is "+(loss-profit));

    }
}
