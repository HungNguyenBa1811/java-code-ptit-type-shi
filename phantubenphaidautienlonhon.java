import java.util.*;

public class phantubenphaidautienlonhon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            int[] ans = new int[n];
            for(int i = 0; i < n; i++)
                a[i] = sc.nextInt();
            Stack<Integer> st = new Stack<>();
            for(int i = n - 1; i >= 0; i--){
                while(!st.empty() && st.peek() <= a[i]){
                    st.pop();
                }
                ans[i] = (!st.empty()) ? st.peek() : -1;
                st.push(a[i]);
            }
            for(int i = 0; i < n; i++)
                System.out.print(ans[i] + " ");
            System.out.println();
        }
        sc.close();
    }
    // Biden
}
