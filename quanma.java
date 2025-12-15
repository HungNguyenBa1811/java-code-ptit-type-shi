import java.util.*;

public class quanma {
    static int[] knightX = { -2, -2, -1, -1, 1, 1, 2, 2 };
    static int[] knightY = { -1, 1, -2, 2, -2, 2, -1, 1 };
    static int[] ke = new int[1001];
    static boolean[][] visited = new boolean[1001][1001];
    static String s1, s2;
    static void input(Scanner sc){
        s1 = sc.next();
        s2 = sc.next();
        visited = new boolean[1001][1001];
    }
    static int BFS(int i, int j, int x, int y){
        if(i == x && j == y) return 0;
        Queue<AbstractMap.SimpleEntry<AbstractMap.SimpleEntry<Integer, Integer>, Integer>> q = new LinkedList<>();
        q.add(new AbstractMap.SimpleEntry<>(new AbstractMap.SimpleEntry<>(i, j), 0));
        visited[i][j] = true;
        while (!q.isEmpty()) {
            AbstractMap.SimpleEntry<AbstractMap.SimpleEntry<Integer, Integer>, Integer> qtop = q.poll();
            if (qtop.getKey().getKey() == x && qtop.getKey().getValue() == y) return qtop.getValue();
            for(int k = 0; k < 8; k++) {
                int i1 = qtop.getKey().getKey() + knightX[k];
                int j1 = qtop.getKey().getValue() + knightY[k];
                int cnt = qtop.getValue();
                if(i1 > 0 && i1 <= 8 && j1 > 0 && j1 <= 8 && !visited[i1][j1]){
                    visited[i1][j1] = true;
                    q.add(new AbstractMap.SimpleEntry<>(new AbstractMap.SimpleEntry<>(i1, j1), cnt + 1));
                }
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            input(sc);
            System.out.println(BFS(s1.charAt(0) - 'a' + 1, s1.charAt(1) - '0', s2.charAt(0) - 'a' + 1, s2.charAt(1) - '0'));
        }
    }
    // Biden
}
