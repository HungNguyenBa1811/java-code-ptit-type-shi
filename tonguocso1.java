import java.util.Scanner;

public class tonguocso1 {
    static int maxn = 2000001;
    static int[] a = new int[maxn];
    static int[] b = new int[maxn];

    public static void main(String[] args) {
        for (int i = 2; i < maxn; i++) {
            if (a[i] == 0) {
                for (int j = i; j < maxn; j += i) {
                    int k = j;
                    while (k % i == 0) {
                        k /= i;
                        b[j] += i;
                    }
                    a[j] = 1;
                }
            }
        }
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        long sum = 0;
        while (T-- > 0) {
            int x = sc.nextInt();
            sum += b[x];
        }
        System.out.print(sum);
        sc.close();
    }
    // Biden
}