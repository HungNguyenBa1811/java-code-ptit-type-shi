import java.util.*;

public class dautuchungkhoan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            for(int i = 0; i < n; i++)
                a[i] = sc.nextInt();
            int[] res = new int[n];
            Stack<AbstractMap.SimpleEntry<Integer, Integer>> st = new Stack<>();
            for(int i = 0; i < n; i++){
                while(!st.isEmpty() && st.peek().getKey() <= a[i]){
                    st.pop();
                }
                res[i] = (st.empty()) ? i + 1 : i - st.peek().getValue();
                st.push(new AbstractMap.SimpleEntry<>(a[i], i));
            }
            for(int i = 0; i < n; i++) System.out.print(res[i] + " ");
            System.out.println();
        }
        sc.close();
    }
    // Biden
}
