package stack;

import java.util.Stack;

public class celebrity_problem {
    public static int celebrity(int[][] arr){
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        for (int i=0;i<n;i++){
            st.push(i);
        }
        while (st.size() >1){
            int a = st.pop();
            int b = st.pop();
            boolean aflag = true , bflag = true;
            if (arr[a][b] == 1){        // A celeb nahi hai
                aflag = false;
            }
            else {                      // arr[a][b] = 0
                bflag = false;          // B celeb nahi hai
            }
            if (arr[b][a] == 1){        // B celeb nahi hai
                bflag = false;
            }
            else {                      // arr[b][a] = 0
                aflag = false;          // A celeb nahi hai
            }
            if (aflag) st.push(a);
            if (bflag) st.push(b);

            if (st.size() == 0) return -1;

            int cle = st.pop();
            for (int j=0;j<n;j++){
                if (j==cle) continue;
                if (arr[cle][j]==1){
                    return -1;
                }
            }
            for (int i=0;i<n;i++){
                if (i==cle) continue;
                if (arr[i][cle]==0) return -1;
            }
            return cle;
        }
        return -1;
    }
    static void main(String[] args) {

    }
}
