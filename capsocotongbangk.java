import java.util.*;

public class capsocotongbangk {
    public static int lower_bound(long[] a, int l, int r, long tar) {
        while (l < r) {
            int m = l + (r - l) / 2;
            if (a[m] < tar) {
                l = m + 1;
            } else {
                r = m;
            }
        }
        return l;
    }

    public static int upper_bound(long[] a, int l, int r, long tar) {
        while (l < r) {
            int m = l + (r - l) / 2;
            if (a[m] <= tar) {
                l = m + 1;
            } else {
                r = m;
            }
        }
        return l;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int n = sc.nextInt();
            long k = sc.nextLong();
            long[] a = new long[n];
            for (int i = 0; i < n; i++)
                a[i] = sc.nextInt();
            Arrays.sort(a);
            long cnt = 0;
            for (int i = 0; i < n - 1; i++) {
                int r = upper_bound(a, i + 1, n, k - a[i]);
                int l = lower_bound(a, i + 1, n, k - a[i]);
                if (r - l > 0)
                    cnt += r - l;
            }
            System.out.println(cnt);
        }
        sc.close();
    }
    // Biden
}
