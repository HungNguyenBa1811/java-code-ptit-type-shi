import java.util.*;

public class rutgonxaukytu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            if (st.empty()) {
                st.push(s.charAt(i));
            } else {
                if (s.charAt(i) == st.peek()) {
                    st.pop();
                } else {
                    st.push(s.charAt(i));
                }
            }
        }
        StringBuilder ans = new StringBuilder();
        for (char x : st) {
            ans.append(x);
        }
        System.out.print((st.empty()) ? "Empty String" : ans);
        sc.close();
    }
    // Biden
}
