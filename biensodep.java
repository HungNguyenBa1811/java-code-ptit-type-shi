import java.util.*;

public class biensodep {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        sc.nextLine();
        while (T-- > 0) {
            String s = sc.nextLine();
            int qual = 0;
            int cnt = 0;
            if (s.charAt(5) < s.charAt(6) && s.charAt(6) < s.charAt(7) && s.charAt(7) < s.charAt(9) && s.charAt(9) < s.charAt(10))
                qual++;
            if (s.charAt(5) == s.charAt(6) && s.charAt(6) == s.charAt(7) && s.charAt(9) == s.charAt(10))
                qual++;
            for (int i = 5; i < s.length(); i++)
                if (s.charAt(i) == '6' || s.charAt(i) == '8')
                    cnt++;
            if (cnt == 5) qual++;
            System.out.println((qual != 0) ? "YES" : "NO");
        }
        sc.close();
    }
    // Biden
}