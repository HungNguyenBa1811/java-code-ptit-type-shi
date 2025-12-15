import java.util.*;

public class tonguocso2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int cnt = 0;
        int[] pr = new int[b + 1];
        for (int i = 1; i <= b / 2; i++) {
            for (int j = i * 2; j <= b; j += i) {
                pr[j] += i;
            }
        }
        for (int i = a; i <= b; i++) {
            if (pr[i] > i) cnt++;
        }
        System.out.print(cnt);
        sc.close();
    }
    // Biden
}
