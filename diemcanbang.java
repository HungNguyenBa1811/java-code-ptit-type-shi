import java.util.*;

public class diemcanbang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n + 1];
            int[] p = new int[n + 1];
            for (int i = 1; i <= n; i++) {
                a[i] = sc.nextInt();
                p[i] = p[i - 1] + a[i];
            }
            int res = -1;
            for (int i = 1; i <= n; i++) {
                if (p[i - 1] == p[n] - p[i]) {
                    res = i;
                    break;
                }
            }
            System.out.println(res);
        }
        sc.close();
    }
    // Biden
}
