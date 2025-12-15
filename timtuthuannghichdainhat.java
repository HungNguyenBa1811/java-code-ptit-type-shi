import java.util.*;

public class timtuthuannghichdainhat {
    static boolean check(String s) {
        for (int i = 0; i < s.length() / 2; i++) {
            if (s.charAt(i) != s.charAt(s.length() - i - 1))
                return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> a = new ArrayList<>();
        Map<String, Integer> mp = new HashMap<>();
        int jmax = -1;
        while (sc.hasNext()) {
            String s = sc.next();
            // if (s.equals("-")) break;
            if (check(s)) {
                a.add(s);
                mp.put(s, mp.getOrDefault(s, 0) + 1);
                jmax = Math.max(jmax, s.length());
            }
        }
        for (String s : a) {
            if (s.length() == jmax && mp.get(s) != 0) {
                System.out.println(s + " " + mp.get(s));
                mp.put(s, 0);
            }
        }
        sc.close();
    }
    // Biden
}
