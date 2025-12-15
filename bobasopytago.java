import java.util.*;

public class bobasopytago {
    public static boolean check(long[] a, int n) {
        Arrays.sort(a);
        for (int i = n - 1; i > 1; i--) {
            int j = 0, k = i - 1;
            while (j < k) {
                long sum = a[j] + a[k] - a[i];
                if (sum == 0) {
                    return true;
                } else if (sum < 0) {
                    j++;
                } else {
                    k--;
                }
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int n = sc.nextInt();
            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
                a[i] *= a[i];
            }
            if (check(a, n)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
        sc.close();
    }
    // Biden
}
