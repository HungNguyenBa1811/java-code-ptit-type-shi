import java.util.*;

public class quayhinhvuong {
    static int BFS(List<Integer> a, List<Integer> b) {
        Queue<AbstractMap.SimpleEntry<List<Integer>, Integer>> q = new LinkedList<>();
        Map<List<Integer>, Boolean> visited = new HashMap<>();
        q.add(new AbstractMap.SimpleEntry<>(a, 0));
        visited.put(a, true);
        while (!q.isEmpty()) {
            AbstractMap.SimpleEntry<List<Integer>, Integer> tmp = q.poll();
            if(tmp.getKey().equals(b)) return tmp.getValue();
            List<Integer> x1 = new ArrayList<>(tmp.getKey());
            int x = x1.get(0);
            int y = x1.get(1);
            int z = x1.get(3);
            int u = x1.get(4);
            x1.set(0, z);
            x1.set(1, x);
            x1.set(3, u);
            x1.set(4, y);
            if (!visited.getOrDefault(x1, false)) {
                q.add(new AbstractMap.SimpleEntry<>(x1, tmp.getValue() + 1));
                visited.put(x1, true);
            }
            
            List<Integer> x2 = new ArrayList<>(tmp.getKey());
            x = x2.get(1);
            y = x2.get(2);
            z = x2.get(4);
            u = x2.get(5);
            x2.set(1, z);
            x2.set(2, x);
            x2.set(4, u);
            x2.set(5, y);
            if (!visited.getOrDefault(x2, false)) {
                q.add(new AbstractMap.SimpleEntry<>(x2, tmp.getValue() + 1));
                visited.put(x2, true);
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            List<Integer> a = new ArrayList<>();
            List<Integer> b = new ArrayList<>();
            for (int i = 0; i < 6; i++)
                a.add(sc.nextInt());
            for (int i = 0; i < 6; i++)
                b.add(sc.nextInt());
            System.out.println(BFS(a, b));
        }
        sc.close();
    }
    // Biden
}
