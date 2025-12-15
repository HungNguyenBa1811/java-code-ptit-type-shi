import java.util.*;

public class so0vaso9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            long n = sc.nextLong();
            Queue<String> q = new LinkedList<>();
            Set<Long> se = new TreeSet<>();
            String s = new String();
            q.add("9");
            while (!q.isEmpty()) {
                s = q.peek(); q.poll();
                long tmp = Long.parseLong(s) % n;
                if (tmp == 0) {
                    System.out.println(s);
                    break;
                }
                if (!se.contains(tmp)) {
                    se.add(tmp);
                    q.add(s + "0");
                    q.add(s + "9");
                }
            }
        }
        sc.close();
    }
    // Biden
}
