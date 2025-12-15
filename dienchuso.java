import java.util.Scanner;
public class dienchuso {
    public static long solve(String a, String b) {
        int n = a.length();
        long ans = 0;
        for (int i = 0; i < n; i++) {
            char ai = a.charAt(i);
            char bi = b.charAt(i);
            if (ai != bi) {
                if (ai == '?') {
                    ans += ('9' - bi) * qmarkcnt(a, i);
                } else {
                    if (ai > bi) {
                        return ans + qmarkcnt(a, i);
                    } else {
                        return ans;
                    }
                }
            }
        }
        return ans;
    }
    
    public static long qmarkcnt(String a, int j){
        j++;
        long cnt = 1;
        for(int i = j; i < a.length(); i++) {
            if (a.charAt(i) == '?') {
                cnt *= 10;
            }
        }
        return cnt;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T;
        T = sc.nextInt();
        while (T-- > 0) {
            String a, b;
            a = sc.next();
            b = sc.next();
            System.out.println(solve(a, b));
        }
        sc.close();
    }
    // Biden
}
