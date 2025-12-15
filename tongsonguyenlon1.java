import java.math.BigInteger;
import java.util.*;

public class tongsonguyenlon1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            String s1 = sc.next();
            String s2 = sc.next();
            BigInteger n1 = new BigInteger(s1);
            BigInteger n2 = new BigInteger(s2);
            System.out.println(n1.add(n2));
        }
        sc.close();
    }
    // Biden
}
