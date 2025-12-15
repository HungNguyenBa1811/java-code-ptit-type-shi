import java.util.*;

public class thugondayso {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        Stack<Integer> st = new Stack<>();
        for (int i : a) {
            if (st.isEmpty()) {
                st.push(i);
            } else {
                if ((st.peek() + i) % 2 != 0) {
                    st.push(i);
                } else {
                    st.pop();
                }
            }
        }
        System.out.println(st.size());
        sc.close();
    }
    // Biden
}
