import java.util.*;

public class mahoadrm {
    static StringBuilder rot (StringBuilder s, int n) {
        int cnt = 0;
        for (int i = 0; i < n; i++) {
            cnt += s.charAt(i) - 'A';
        }
        cnt %= 26;
        for (int i = 0; i < n; i++) {
            int tmp = s.charAt(i) - 'A' + cnt;
            s.setCharAt(i, (char) (tmp % 26 + 'A'));
        }
        return s;
    }
    static StringBuilder merge (StringBuilder s1, StringBuilder s2, int n) {
        for (int i = 0; i < n; i++) {
            int tmp = s1.charAt(i) - 'A' + s2.charAt(i) - 'A';
            s1.setCharAt(i, (char) (tmp % 26 + 'A'));
        }
        return s1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            String s = sc.next().toUpperCase();
            int n = s.length();
            // Divide
            StringBuilder s1 = new StringBuilder(s.substring(0, n / 2));
            StringBuilder s2 = new StringBuilder(s.substring(n / 2));
            // Rotate
            s1 = rot(s1, n / 2);
            s2 = rot(s2, n / 2);
            // Merge
            System.out.println(merge(s1, s2, n / 2));
        }
        sc.close();
    }
    // Biden
}
