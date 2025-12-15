import java.math.BigInteger;
import java.util.*;

public class boisochungnhonhat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            BigInteger s1 = sc.nextBigInteger();
            BigInteger s2 = sc.nextBigInteger();
            BigInteger g = s1.gcd(s2);
            System.out.println(s1.divide(g).multiply(s2));
        }
        sc.close();
    }
    // Biden
}
