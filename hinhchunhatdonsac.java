import java.io.*;
import java.util.*;

public class hinhchunhatdonsac {
    static long solve(int[] a, int n) {
        Stack<AbstractMap.SimpleEntry<Integer, Integer>> st = new Stack<>();
        long ans = 0;
        for (int i = 0; i < n; i++) {
            int start = i;
            while (!st.isEmpty() && st.peek().getValue() > a[i]) {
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
        return ans;
    }
    public static void main(String[] args) throws Exception {
        File inp = new File("DATA.in");
        if (inp.exists()) {
            System.setIn(new FileInputStream(inp));
            System.setOut(new PrintStream("DATA.out"));
        }
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            b[i] = m - a[i];
        }
        System.out.print(Math.max(solve(a, n), solve(b, n)));
        sc.close();
    }
    // Biden
}
