import java.util.*;

public class mangdoixung {
    public static boolean check(int[] a, int n) {
        for (int i = 0; i < n / 2; i++) {
            if (a[i] != a[n - 1 - i]) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            for(int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            System.out.println((check(a, n)) ? "YES" : "NO");
        }
        sc.close();
    }
    // Biden
}
