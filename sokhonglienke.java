import java.util.*;

public class sokhonglienke {
    public static String solve(String s) {
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            sum += s.charAt(i) - '0';
            if (i == 0) continue;
            if (Math.abs(s.charAt(i - 1) - s.charAt(i)) != 2) return "NO";
        }
        return (sum % 10 == 0) ? "YES" : "NO";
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
