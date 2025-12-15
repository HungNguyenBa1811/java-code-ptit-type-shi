import java.math.*;
import java.util.*;

public class timsodu {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int T = s.nextInt();
        while (T-- > 0) 
            System.out.println(((new BigInteger(s.next())).mod(new BigInteger("4")).intValue() % 5 == 0) ? 4 : 0);
        s.close();
    }
    // Biden
}