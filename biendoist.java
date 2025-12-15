import java.util.*;

public class biendoist {
    static int BFS(int s, int t){
        Queue<AbstractMap.SimpleEntry<Integer, Integer>> q = new LinkedList<>();
        Map<Integer, Boolean> visited = new HashMap<>();
        q.add(new AbstractMap.SimpleEntry<>(s, 0));
        while (q.peek().getKey() != t) {
            AbstractMap.SimpleEntry<Integer, Integer> x = q.poll();
            int tmp = x.getKey();
            int step = x.getValue();
            visited.put(tmp, true);
            if (tmp < t && !visited.getOrDefault(tmp * 2, false)) {
                q.add(new AbstractMap.SimpleEntry<>(tmp * 2, step + 1));
            }
            if (!visited.getOrDefault(tmp - 1, false)) {
                q.add(new AbstractMap.SimpleEntry<>(tmp - 1, step + 1));
            }
        }
        return q.peek().getValue();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int s = sc.nextInt();
            int t = sc.nextInt();
            System.out.println(BFS(s, t));
        }
        sc.close();
    }
    // Biden
}
