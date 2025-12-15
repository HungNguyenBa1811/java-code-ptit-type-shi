import java.util.*;

public class hieusonguyenlon1 {
    public static void dif_(StringBuilder s1, StringBuilder s2) {
        int tmp = 0;
        for (int i = s1.length() - 1; i > -1; i--) {
            int dif = (int) (s1.charAt(i) - '0') - (s2.charAt(i) - '0') - tmp;
            if (dif < 0) {
                tmp = 1;
                dif += 10;
            } else
                tmp = 0;
            s1.setCharAt(i, (char) ('0' + dif));
        }
        System.out.println(s1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            StringBuilder s1 = new StringBuilder(sc.next());
            StringBuilder s2 = new StringBuilder(sc.next());
            while (s1.length() > s2.length()) s2.insert(0, "0");
            while (s1.length() < s2.length()) s1.insert(0, "0");
            if (s1.toString().compareTo(s2.toString()) < 0) {
                StringBuilder tmp = s1;
                s1 = s2;
                s2 = tmp;
            }
            dif_(s1, s2);
        }
        sc.close();
    }
    // Biden
}