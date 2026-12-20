package string;

import java.lang.StringBuilder;

public class reverse {
    public static void main(String[] args) {
        String s = "kamran";
        StringBuilder sb = new StringBuilder(s);
//        sb.reverse();
//        System.out.println(sb);

        int i=0;
        int j = sb.length()-1;
        while (i<=j){
            char  temp = sb.charAt(i);
             char temp2 = sb.charAt(j);
             sb.setCharAt(i,temp2);
             sb.setCharAt(j,temp);
             i++;
             j--;

        }
        System.out.println(sb);
    }
}
