import java.util.*;

public class giaocuahaidayso {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, m;
        n = sc.nextInt();
        m = sc.nextInt();
        int[] a = new int[n];
        int[] b = new int[m];
        int[] dema = new int[1005];
        int demb[] = new int[1005];
        for (int i = 0; i < 1001; i++) {
            dema[i] = 0;
            demb[i] = 0;
        }
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            dema[a[i]] = 1;
        }
        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
            demb[b[i]] = 1;
        }
        Arrays.sort(b);
        for (int i = 1; i < 1001; i++) {
            if (dema[i] == 1 && demb[i] == 1) {
                System.out.print(i + " ");
            }
        }
        sc.close();
    }
    // Biden
}
