import java.util.*;

public class sodep2 {
    public static String check(String s) {
        int n = s.length();
        long sum = 0;
        if (s.charAt(0) != '8' || s.charAt(n - 1) != '8')
            return "NO";
        for (int i = 0; i < n / 2; i++) {
            if ((s.charAt(i) != s.charAt(n - 1 - i)))
            return "NO";
        }
        for (int i = 0; i < n; i++) {
            sum += s.charAt(i) - '0';
        }
        if (sum % 10 != 0) return "NO";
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