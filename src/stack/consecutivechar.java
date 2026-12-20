package stack;

import java.util.Stack;

public class consecutivechar {
    static String removeconsecutivechar(String s) {
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (st.isEmpty() || st.peek() != ch) {
                st.push(ch);
            }
        }
        StringBuilder ans = new StringBuilder();
        for (char ch : st) {
            ans.append(ch);
        }
        return ans.toString();
    }
    static void main(String[] args) {
        String s = "aaaaabbcccdaa";
        System.out.println(removeconsecutivechar(s));
    }
}
