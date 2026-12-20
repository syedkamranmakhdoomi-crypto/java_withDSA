package method_or_function;

public class return_type {

    public static double fact(double x){
        double fact =1;
        for (int i=1;i<=x;i++){
            fact*=i;
        }
        return fact;
    }
    public static void main(String[] args) {
        System.out.println(fact(6));
    }
}
