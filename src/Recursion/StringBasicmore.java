package Recursion;


import java.util.ArrayList;

public class StringBasicmore {
    public static void main(String[] args) {
        String str = "kamran";
        change(str);
        System.out.println(str);

        String[] arr = {"santaosh","hsghs","syed","kamrab"};

        ArrayList<String> al = new ArrayList<>();
        al.add("kamran");
        al.add("umang");
        al.add("syed");
        al.add("makhdoomi");

        System.out.println(al);
        change2(al);
        System.out.println(al);
    }
    public static void change(String s){
        s = "makhdoomi";   // copy pass hota hai
    }
    public static void change2(ArrayList<String> al){
        al.add("unknown");  // yes , change
    }
}
