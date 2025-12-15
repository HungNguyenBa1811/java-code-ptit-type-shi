import java.util.*;

public class dayngoacdungdainhat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            String s = sc.next();
            Stack<Integer> st = new Stack<>();
            st.push(-1);
            int ans = 0;
            for(int i = 0; i < s.length(); i++){
                if(s.charAt(i) == '(') st.push(i);
                else {
                    st.pop();
                    if(!st.empty()) ans = Math.max(ans, i - st.peek());
                    else st.push(i);
                }
            }
            System.out.println(ans);
        }
        sc.close();
    }
    // Biden
}
