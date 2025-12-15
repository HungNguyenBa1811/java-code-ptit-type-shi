import java.util.*;

public class hinhsao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Map<Integer, Integer> mp = new HashMap<>();
        for (int i = 0; i < n - 1; i++) {
            int x = sc.nextInt();
            int y = sc.nextInt();
            mp.put(x, mp.getOrDefault(x, 0) + 1);
            mp.put(y, mp.getOrDefault(y, 0) + 1);
        }
        boolean f = false;
        for (int i = 1; i <= n; i++) {
            if (mp.getOrDefault(i, 0) == n - 1) {
                f = true;
                break;
            }
        }
        System.out.println((f) ? "Yes" : "No");
        sc.close();
    }
    // Biden
}
