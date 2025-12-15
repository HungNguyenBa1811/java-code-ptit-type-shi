import java.util.*;

public class tapturiengcuahaixau {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        sc.nextLine();
        while (T-- > 0) {
            String s1 = sc.nextLine();
            String s2 = sc.nextLine();
            String[] w1 = s1.toLowerCase().trim().split("\\s+");
            String[] w2 = s2.toLowerCase().trim().split("\\s+");
            Arrays.sort(w1);
            Map<String, Integer> mp = new HashMap<>();
            for (String x : w2) {
                mp.put(x, 1);
            }
            for (String x : w1) {
                if (mp.getOrDefault(x, 0) == 0) {
                    System.out.print(x + " ");
                    mp.put(x, 1);
                }
            }
            System.out.println();
        }
        sc.close();
    }
    // Biden
}