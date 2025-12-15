import java.util.*;

public class xaudoixung {
    public static String solve(String s) {
        int n = s.length();
        int dif = 0;
        for(int i = 0; i < n / 2; i++) {
            if (s.charAt(i) != s.charAt(n - 1 - i))
                dif++;
        }
        if (n % 2 == 0 && dif == 1) return "YES";
        if (n % 2 == 1 && dif <= 1) return "YES";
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
