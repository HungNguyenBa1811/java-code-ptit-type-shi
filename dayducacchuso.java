import java.util.*;

public class dayducacchuso {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            long n = sc.nextLong();
            if (n == 0) {
                System.out.println("Impossible");
                continue;
            }
            long mul = 1;
            Set<Character> se = new HashSet<>();
            while (true) {
                String s = Long.toString(n * mul);
                for (int i = 0; i < s.length(); i++) {
                    se.add(s.charAt(i));
                }
                if (se.size() == 10) {
                    System.out.println(n * mul);
                    break;
                }
                mul++;
            }
        }
        sc.close();
    }
    // Biden
}
