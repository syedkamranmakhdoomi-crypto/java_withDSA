package Recursion;

import java.util.*;

public class lookand_say {
    static void main(String[] args) {
        System.out.print(Look(6));

    }
    public static String Look(int n){
        if (n==1) return "1";
        String s = Look(n-1);
        String ans = "";
        int i=0,j=0;
        while (j<s.length()){
            if (s.charAt(i)==s.charAt(j)){
                j++;
            }
            else {
                int freq = j-i;
                ans+=freq;
                ans+=s.charAt(i);
                i=j;
            }
        }
        int freq = j-i;
        ans+=freq;
        ans+=s.charAt(i);
        i=j;
        return ans;
    }
}
