package string;

import java.util.Scanner;

public class passstringtomethod {
    public static void change(String x){
        x = " syed kammy";   // NOT CHANGE --> IMMUTABLE
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = "Kamran makhdoomi";
        System.out.println(s);
        change(s);
        System.out.println(s);
    }
}
