import java.math.BigInteger;
import java.util.*;

public class chiahetcho11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            String s = sc.next();
            BigInteger n = new BigInteger(s);
            if(n.mod(new BigInteger("11")) == BigInteger.ZERO)
                System.out.println(1);
            else
                System.out.println(0);
        }
        sc.close();
    }
    // Biden
}