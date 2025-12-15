import java.util.*;

public class boisonhonhatcuansonguyenduongdautien {
    public static long gcd(long a, long b){
        if (b == 0) return a;
        return gcd(b, a % b);
    }
    public static long lcm(long a, long b){
        return a / gcd(a, b) * b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            long n = sc.nextLong();
            long ans = 1;
            for(long i = 2; i <= n; i++){
                ans = lcm(ans, i);
            }
            System.out.println(ans);
        }
        sc.close();
    }
    // Biden
}
