import java.util.Arrays;
import java.util.Scanner;

public class daodau {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, k;
        n = sc.nextInt();
        k = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        Arrays.sort(a);
        int i = 0;
        while (a[i] < 0 && i < n && k-- > 0) {
            a[i] = - a[i];
            i++;
        }
        if(k % 2 == 1) {
            int jmin = 10000007;
            int jidx = -1;
            for (int j = 0; j < n; j++){
                if (a[j] < jmin) {
                    jmin = a[j];
                    jidx = j;
                }
            }
            a[jidx] = -a[jidx];
        }
        long sum = 0;
        for (int j = 0; j < n; j++) {
            sum += a[j];
        }
        System.out.println(sum);
        sc.close();
    }
    // Biden
}
