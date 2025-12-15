import java.util.*;

public class sodep3 {
    public static String check(String s) {
        int n = s.length();
        for (int i = 0; i < n; i++) {
            if ((0b10101100 & (1 << (s.charAt(i) - '0'))) == 0) 
                return "NO";
        }
        for (int i = 0; i < n / 2; i++) {
            if ((s.charAt(i) != s.charAt(n - 1 - i)))
                return "NO";
        }
        return "YES";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            String s = sc.next();
            System.out.println(check(s));
        }
        sc.close();
    }
    // Biden
}