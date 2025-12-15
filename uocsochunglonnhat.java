import java.util.*;

public class uocsochunglonnhat {
    public static long gcd(long a, long b) {
        if (b == 0)
            return a;
        return gcd(b, a % b);
    }
    static long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int n = sc.nextInt();
            long[] a = new long[n + 5];
            long[] b = new long[n + 5];
            for(int i = 0; i < n; i++)
                a[i] = sc.nextLong();
            b[0] = a[0];
            b[n] = a[n - 1];
            for(int i = 1; i < n; i++) 
                b[i] = lcm(a[i], a[i - 1]);
            for(int i = 0; i <= n; i++) System.out.print(b[i] + " ");
            System.out.println();
        }
        sc.close();
    }
    // Biden
}
