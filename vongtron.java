import java.util.*;

public class vongtron {
    static int search(String s, char x, int st, int en) {
        for (int i = st; i <= en; i++) {
            if (s.charAt(i) == x) return i;
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int res = 0;
        Map<Character, Integer> mp = new HashMap<>();
        for (int i = 0; i < 52; i++) {
            if (mp.getOrDefault(s.charAt(i), 0) == 0) {
                mp.put(s.charAt(i), 1);
                int idx1 = i;
                int idx2 = search(s, s.charAt(i), i + 1, 51);
                Map<Character, Integer> check = new HashMap<>();
                for (int j = idx1 + 1; j < idx2; j++) {
                    if (check.getOrDefault(s.charAt(j), 0) == 0) {
                        check.put(s.charAt(j), 1);
                        if (search(s, s.charAt(j), j + 1, idx2 - 1) == -1) res++;
                    }
                }
            }
        }
        System.out.println((int) (res / 2));
        sc.close();
    }
    // Biden
}
