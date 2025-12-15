import java.util.*;

public class demsolanxuathien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        int d = 1;
        while (T-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            Map<Integer, Integer> dem = new HashMap<>();
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
                dem.put(a[i], dem.getOrDefault(a[i], 0) + 1);
            }
            System.out.println("Test " + d + ":");
            d++;
            for (int i = 0; i < n; i++) {
                if (dem.containsKey(a[i])) {
                    System.out.println(a[i] + " xuat hien " + dem.get(a[i]) + " lan");
                    dem.remove(a[i]);
                }
            }
        }
        sc.close();
    }
    // Biden
}
