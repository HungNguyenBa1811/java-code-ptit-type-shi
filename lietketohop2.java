import java.util.*;

public class lietketohop2 {
    static int[] X = new int[100];
    static int n, k, cnt = 0;
    public static void in() {
        for(int i = 1; i <= k; i++){
            System.out.print(X[i]);
        }
        System.out.print(" ");
        cnt++;
    }
    public static void Try(int i) {
        for(int j = X[i - 1] + 1; j <= n - k + i; j++) {
            X[i] = j;
            if(i == k)
                in();
            else
                Try(i + 1);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        k = sc.nextInt();
        Try(1);
        System.out.println();
        System.out.print("Tong cong co " + cnt + " to hop");
        sc.close();
    }
    // Biden
}
