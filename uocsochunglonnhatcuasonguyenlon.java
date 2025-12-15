import java.util.*;

public class uocsochunglonnhatcuasonguyenlon {
    public static long gcd(long a, long b) {
        if (b == 0)
            return a;
        return gcd(b, a % b);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            long n = sc.nextLong();
            String s = sc.next();
            long res = 0;
            for (int i = 0; i < s.length(); i++) {
                res = res * 10 + s.charAt(i) - '0';
                res %= n;
            }
            System.out.println(gcd(n, res));
        }
        sc.close();
    }
    // Biden
}