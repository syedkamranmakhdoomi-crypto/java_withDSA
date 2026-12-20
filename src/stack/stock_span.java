import java.util.ArrayList;
import java.util.Stack;

class pair {
    int val;
    int idx;

    pair(int val, int idx) {
        this.val = val;
        this.idx = idx;
    }
}
public class stock_span {
    public static ArrayList<Integer> calculateSpan(int[] arr) {
        int n = arr.length;
        int[] span = new int[n];
        Stack<pair> st = new Stack<>();
        pair p = new pair(arr[0], 0);
        st.push(p);
        span[0] = 1;
        for (int i = 1; i < n; i++) {
            while (st.size() > 0 && st.peek().val <= arr[i]) st.pop();
            if (st.size() == 0) span[i] = i - (-1);
            else span[i] = i - st.peek().idx;
            st.push(new pair(arr[i], i));
        }
        ArrayList<Integer> ans = new ArrayList<>();
        for (int ele : span) ans.add(ele);
        return ans;
    }
    static void main(String[] args) {
        int[] arr = {100, 80, 60, 70, 60, 75, 85};
        ArrayList<Integer> result = calculateSpan(arr);
        System.out.println(result);
    }
}





