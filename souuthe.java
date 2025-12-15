import java.util.*;

public class souuthe {
    public static String solve(String s) {
        int n = s.length();
        int l = 0;
        int c = 0;
        if (s.charAt(0) == '0')
            return "INVALID";
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) < '0' || s.charAt(i) > '9')
                return "INVALID";
            if ((s.charAt(i) - '0') % 2 == 0)
                c++;
        }
        l = n - c;
        if (l > c && n % 2 == 1)
            return "YES";
        if (l < c && n % 2 == 0)
            return "YES";
        return "NO";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            String s = sc.next();
            System.out.println(solve(s));
        }
        sc.close();
    }
    // Biden
}