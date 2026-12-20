package string;



public class StringBuilder {
    public static void main(String[] args) {
        java.lang.StringBuilder s = new java.lang.StringBuilder("kamran");
        System.out.println(s.length()+" "+s.capacity());
        System.out.println(s);
        s.append("makhdoomi");
        System.out.println(s);
        s.setCharAt(1,'o');
        System.out.println(s);
    }
}