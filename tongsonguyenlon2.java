import java.math.BigInteger;
import java.util.*;

public class tongsonguyenlon2 {
    public static StringBuilder clean(StringBuilder s) {
        int i = 0;
        while (i < s.length() && s.charAt(i) == '0') i++;
        s.delete(0, i);
        if (s.length() == 0) s.append('0');
        return s;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder s1 = clean(new StringBuilder(sc.next()));
        StringBuilder s2 = clean(new StringBuilder(sc.next()));
        BigInteger n1 = new BigInteger(s1.toString());
        BigInteger n2 = new BigInteger(s2.toString());
        System.out.println(n1.add(n2));
        sc.close();
    }
    // Biden
}
