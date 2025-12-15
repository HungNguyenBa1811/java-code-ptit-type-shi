import java.util.*;

public class sochinhphuong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            long n = sc.nextLong();
            long x = (long) Math.sqrt(n);
            System.out.println((x * x == n) ? "YES" : "NO");
        }
        sc.close();
    }
    // Biden
}
