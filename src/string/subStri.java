package string;

public class subStri {
    public static void main(String[] args) {
        String s = "gopi";

//        for (int i=0;i<s.length();i++){
//            char ch = s.charAt(i);
//            for (int j=0;j<=i;j++){
//                System.out.print(s.charAt(j)+" ");
//            }
//            System.out.println();
//        }

        for (int i=0;i<s.length();i++) {
            for (int j=i+1;j<=s.length();j++){
                System.out.print(s.substring(i,j)+" ");
            }
            System.out.println();
        }
    }
}
