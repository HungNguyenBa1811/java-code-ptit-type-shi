import java.util.*;

public class hopcuahaidayso {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, m;
        n = sc.nextInt();
        m = sc.nextInt();
        int[] a = new int[n];
        int[] b = new int[m];
        int[] dem = new int[1005];
        for (int i = 0; i < 1001; i++) {
            dem[i] = 0;
        }
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            dem[a[i]] = 1;
        }
        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
            dem[b[i]] = 1;
        }
        for (int i = 1; i < 1001; i++) {
            if (dem[i] == 1) {
                System.out.print(i + " ");
            }
        }
        sc.close();
    }
    // Biden
}
