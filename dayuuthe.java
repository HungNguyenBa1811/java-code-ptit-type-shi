import java.util.*;

public class dayuuthe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        sc.nextLine();
        while (T-- > 0) {
            String s = sc.nextLine();
            String[] w = s.trim().split("\\s+");
            int c = 0, l = 0;
            for (String x : w) {
                if ((x.charAt(x.length() - 1) - '0') % 2 == 0) c++;
                else l++;
            }
            if (l > c && w.length % 2 == 1)
                System.out.println("YES");
            else if (l < c && w.length % 2 == 0)
                System.out.println("YES");
            else
                System.out.println("NO");
        }
        sc.close();
    }
    // Biden
}
