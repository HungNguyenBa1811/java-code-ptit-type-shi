import java.util.*;
import java.io.*;
import java.math.BigInteger;

public class tachdoivatinhtong {
    public static void solve(String s) {
        while (s.length() != 1) {
            BigInteger n1 = new BigInteger(s.substring(0, s.length() / 2));
            BigInteger n2 = new BigInteger(s.substring(s.length() / 2));
            BigInteger ans = n1.add(n2);
            s = ans.toString();
            System.out.println(s);
        }
    }

    public static void main(String[] args) throws IOException {
        File f = new File("DATA.in");
        Scanner sc = new Scanner(f);
        String s = sc.next();
        solve(s);
        sc.close();
    }
    // Biden
}
