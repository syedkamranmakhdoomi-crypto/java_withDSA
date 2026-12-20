package string;

public class interning_New_key {
    public static void main(String[] args) {
//        String s1 = "kamran";   // IMMUTABLE --> NOT CHANGE
//        s1+=" makhdoomi";  // NOT ACCATUALY ADD, IT IS NEW STRING MAKE

        String s = new String("kamran");
        String s1 = new String("kamran");
        System.out.println(s==s1);  // FALSE
        System.out.println(s.equals(s1));  // TRUE


        String x = "kamran";
        String y = "kamran";
        System.out.println(x==y);  // TRUE

    }
}
