import java.util.*;

public class loaibo100 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            String s = sc.next();
            Stack<Integer> st = new Stack<>();
            for (int i = 0; i < s.length(); i++) {
                if (st.size() < 2)
                    st.push(i);
                else {
                    if (s.charAt(i) == '0' && s.charAt(st.peek()) == '0'
                            && s.charAt(st.elementAt(st.size() - 2)) == '1') {
                        st.pop();
                        st.pop();
                    } else {
                        st.push(i);
                    }
                }
            }
            int ans = 0;
            for (int i = 1; i < st.size(); i++) {
                ans = Math.max(ans, st.elementAt(i) - st.elementAt(i - 1) - 1);
            }

            if (!st.empty()) {
                ans = Math.max(ans, st.elementAt(0));
                ans = Math.max(ans, s.length() - st.peek() - 1);
            } else {
                ans = s.length();
            }
            System.out.println(ans);
        }
        sc.close();
    }
    // Biden
}