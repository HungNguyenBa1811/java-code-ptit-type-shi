import java.util.*;

public class hinhchunhatlonnhat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++)
                a[i] = sc.nextInt();
            Stack<AbstractMap.SimpleEntry<Integer, Integer>> st = new Stack<>();
            long ans = 0;
            for (int i = 0; i < n; i++) {
                int start = i;
                while(!st.isEmpty() && st.peek().getValue() > a[i]){
                    AbstractMap.SimpleEntry<Integer, Integer> tmp = st.peek();
                    st.pop();
                    ans = Math.max(ans, (long) tmp.getValue() * (i - tmp.getKey()));
                    start = tmp.getKey();
                }
                st.push(new AbstractMap.SimpleEntry<>(start, a[i]));
            }
            while (!st.isEmpty()) {
                AbstractMap.SimpleEntry<Integer, Integer> tmp = st.peek();
                st.pop();
                ans = Math.max(ans, (long) tmp.getValue() * (n - tmp.getKey()));
            }
            System.out.println(ans);
        }
        sc.close();
    }
    // Biden
}
