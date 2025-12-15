import java.util.*;

public class dayconlientieptongbangk {
    static String solve(long[] a, int n, long k) {
        int st = 0;
        long sum = 0;
        for (int en = 0; en < n; en++) {
            sum += a[en];
            while (sum > k && st <= en) {
                sum -= a[st];
                st++;
            }
            if (sum == k && st <= en) return "YES";
        }
        return "NO";
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int n = sc.nextInt();
            long k = sc.nextLong();
            long[] a = new long[n];
            for (int i = 0; i < n; i++)
                a[i] = sc.nextLong();
            System.out.println(solve(a, n, k));
        }
        sc.close();
    }
    // Biden
}
