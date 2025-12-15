import java.util.*;

public class xaukhacnhaudainhat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            String s1 = sc.next();
            String s2 = sc.next();
            System.out.println((s1.equals(s2)) ? "-1" : Math.max(s1.length(), s2.length()));
        }
        sc.close();
    }
    // Biden
}
