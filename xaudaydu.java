import java.util.*;

public class xaudaydu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            String s = sc.next().toLowerCase();
            int k = sc.nextInt();
            Set<Character> se = new HashSet<>();
            for (int i = 0; i < s.length(); i++) {
                se.add(s.charAt(i));
            }
            System.out.println((se.size() + k < 26) ? "NO" : "YES");
        }
        sc.close();
    }
    // Biden
}
