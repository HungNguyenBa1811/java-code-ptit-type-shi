import java.util.*;

public class diachiemail {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        sc.nextLine();
        Map<String, Integer> mp = new HashMap<>();
        while (T-- > 0) {
            String s = sc.nextLine();
            String[] w = s.toLowerCase().trim().split("\\s+");
            String ans = w[w.length - 1];
            for (int i = 0; i < w.length - 1; i++) {
                ans += w[i].charAt(0);
            }
            mp.put(ans, mp.getOrDefault(ans, 0) + 1);
            if (mp.get(ans) > 1) {
                ans += mp.get(ans);
            }
            System.out.println(ans + "@ptit.edu.vn");
        }
        sc.close();
    }
    // Biden
}