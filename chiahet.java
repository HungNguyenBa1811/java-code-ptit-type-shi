import java.math.BigInteger;
import java.util.*;

public class chiahet {
    public static String solve(BigInteger s1, BigInteger s2) {
        if (s1.mod(s2).equals(BigInteger.ZERO) || s2.mod(s1).equals(BigInteger.ZERO)) return "YES";
        return "NO";
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            BigInteger s1 = sc.nextBigInteger();
            BigInteger s2 = sc.nextBigInteger();
            System.out.println(solve(s1, s2));
        }
        sc.close();
    }
    // Biden
}
