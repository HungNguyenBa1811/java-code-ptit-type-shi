import java.util.*;

public class luachonthamlam {
    static List<Integer> v = new ArrayList<>();
    static void resize(int len, int def_val) {
        int tmp = v.size();
        if (len < tmp) {
            for (int i = tmp - 1; i >= len; i--) {
                v.remove(i);
            }
        } else if (len > tmp) {
            for (int i = tmp; i < len; i++) {
                v.add(def_val);
            }
        }
    }
    static String jmin(int m, int s) {
        if (s > m * 9 || m > 1 && s == 0)
            return "-1";
        resize(m, 0);
        StringBuilder res = new StringBuilder();
        s -= 1;
        for (int i = m - 1; i >= 0; i--) {
            if (s > 9) {
                v.set(i, 9);
                s -= 9;
            } else {
                v.set(i, s);
                s = 0;
            }
        }
        v.set(0, v.get(0) + 1);
        for (int i = 0; i < m; i++) {
            res.append((char) (v.get(i) + '0'));
        }
        v.clear();
        return res.toString();
    }
    static String jmax(int m, int s) {
        if (s > m * 9 || m > 1 && s == 0)
            return "-1";
        resize(m, 0);
        StringBuilder res = new StringBuilder();
        for (int i = 0; i < m; i++) {
            if (s > 9) {
                v.set(i, 9);
                s -= 9;
            } else {
                v.set(i, s);
                s = 0;
            }
        }
        for (int i = 0; i < m; i++) {
            res.append((char) (v.get(i) + '0'));
        }
        v.clear();
        return res.toString();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        System.out.println(jmin(n, m) + " " + jmax(n, m));
        sc.close();
    }   
    // Biden
}
