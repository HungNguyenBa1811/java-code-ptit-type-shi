import java.util.*;

public class solocphat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int n = sc.nextInt();
            Queue<String> q = new LinkedList<>();
            List<String> ans = new ArrayList<>();
            String s = new String();
            q.add("6"); ans.add("6");
            q.add("8"); ans.add("8");
            while(true){
                s = q.peek(); q.poll();
                if(s.length() == n) break;
                q.add(s + "6"); ans.add(s + "6");
                q.add(s + "8"); ans.add(s + "8");
            }
            Collections.reverse(ans);
            System.out.println(ans.size());
            for(String x : ans) System.out.print(x + " ");
            System.out.println();
        }
        sc.close();
    }
    // Biden
}
