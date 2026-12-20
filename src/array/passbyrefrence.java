package array;

import java.util.Scanner;

public class passbyrefrence {
    public static void change(int []x){
        x[3] = 99;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int []x = {10,3,34,65};
        change(x);
        System.out.println(x[3]);     // ARRAY ME CHANGE HO JAYEGA BCZ address chala gya h
    }
}
