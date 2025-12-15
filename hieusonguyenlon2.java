import java.util.*;

public class hieusonguyenlon2 {
    public static void dif_(StringBuilder s1, StringBuilder s2, boolean isNegative) {
        int tmp = 0;
        for (int i = s1.length() - 1; i > -1; i--) {
            int dif = (int) (s1.charAt(i) - '0') - (s2.charAt(i) - '0') - tmp;
            if (dif < 0) {
                tmp = 1;
                dif += 10;
            } else tmp = 0;
            s1.setCharAt(i, (char) ('0' + dif));
        }
        System.out.println(((isNegative) ? "-" : "") + clean(s1));
    }

    public static StringBuilder clean(StringBuilder s) {
        int i = 0;
        while (i < s.length() && s.charAt(i) == '0') i++;
        s.delete(0, i);
        if (s.length() == 0) s.append('0');
        return s;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = 1;
        while (T-- > 0) {
            StringBuilder s1 = clean(new StringBuilder(sc.next()));
            StringBuilder s2 = clean(new StringBuilder(sc.next()));
            while (s1.length() > s2.length()) s2.insert(0, "0");
            while (s1.length() < s2.length()) s1.insert(0, "0");
            boolean check = false;
            if (s1.toString().compareTo(s2.toString()) < 0) {
                StringBuilder tmp = s1;
                s1 = s2; 
                s2 = tmp;
                check = true;
            }
            dif_(s1, s2, check);
        }
        sc.close();
    }
    // Biden
}