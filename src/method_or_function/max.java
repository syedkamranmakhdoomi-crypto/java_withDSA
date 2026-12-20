package method_or_function;

public class max {
    public static void max(int a,int b,int c){
        System.out.println(Math.max(a,Math.max(b,c)));
    }
    public static void main(String[] args) {
        max(4,4,4);
    }
}
