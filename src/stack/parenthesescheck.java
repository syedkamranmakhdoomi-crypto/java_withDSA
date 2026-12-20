package stack;

import java.util.Stack;

public class parenthesescheck {
    static boolean checkparenthesis(String st){
        Stack<Character> s = new Stack<>();

        if (st.length() % 2!= 0){
            return false;
        }
        int i = 0;
        while (i < st.length()) {
            char ch = st.charAt(i);
            if (ch == '(' || ch == '{' || ch == '[') {      // push element
                s.push(ch);
            }
            else {
                if (s.size() == 0) {    // check if not any open bracket add that mean size empty (closed bracket) not consider 
                    return  false;
                }
                char top = s.peek();            // opening bracket
                if (top == '(' && ch == ')') return true;
                if (top == '{' && ch == '}') return true;
                if (top == '[' && ch == ']') return true;
                else return false;
            }
            i++;
        }
        return (s.size() == 0);
    }
    static void main(String[] args) {
        String st = "{([])}()";

        System.out.println(checkparenthesis(st));
    }
}
