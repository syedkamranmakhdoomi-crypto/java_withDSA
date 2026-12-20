package Recursion;

import java.util.*;

public class generate_parenthesis {
    static void main(String[] args) {
        int n = 5;
        List<String> ans = new ArrayList<>();
        parenthesis(n,0,0,ans,"");
        System.out.println(ans);
    }
    public static void parenthesis(int n,int l,int r,List<String> ans,String s){
        if (r==n){
            ans.add(s);
            return;
        }
        if(l<n) parenthesis(n,l+1,r,ans,s+"(");
        if (r<l) parenthesis(n,l,r+1,ans,s+")");

    }
}
