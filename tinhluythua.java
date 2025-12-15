import java.util.*;

public class tinhluythua {
    static long MOD = 1000000007;

    public static long powMod(long a, long b) {
        if (b == 0)
            return 1;
        long c = powMod(a, b / 2);
        if (b % 2 == 0)
            return ((c % MOD) * (c % MOD)) % MOD;
        return ((((c % MOD) * (c % MOD)) % MOD) * (a % MOD)) % MOD;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a, b;
        while (true) {
            a = sc.nextLong();
            b = sc.nextLong();
            if (a == 0 && b == 0) break;
            System.out.println(powMod(a, b));
        }
        sc.close();
    }
    // Biden
}
