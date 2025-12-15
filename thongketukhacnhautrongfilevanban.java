import java.util.*;
import java.io.*;

public class thongketukhacnhautrongfilevanban {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("VANBAN.in"));
        int n = sc.nextInt();
        sc.nextLine();
        Map<String, Integer> mp = new HashMap<>();
        while (n-- > 0) {
            String s = sc.nextLine();
            String[] w = s.trim().toLowerCase().split("[^a-z0-9]+");
            for(int i = 0; i < w.length; i++) {
                if (!w[i].isEmpty()) {
                    mp.put(w[i], mp.getOrDefault(w[i], 0) + 1);
                }
            }
        }
        mp.entrySet().stream()
            .sorted(
                Map.Entry
                    .<String, Integer>comparingByValue(Comparator.reverseOrder())
                    .thenComparing(Map.Entry.comparingByKey())
            )
            .forEach(e -> System.out.println(e.getKey() + ' ' + e.getValue()));
        sc.close();
    }
    // Biden
}
