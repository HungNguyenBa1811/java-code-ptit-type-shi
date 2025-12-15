import java.util.*;
import java.io.*;

public class daycontangdan {
    static int[] a = new int[25];
    static int[] X = new int[25];
    static int n;
    static ArrayList<String> ans = new ArrayList<>();
    static void Try(int i, int pos) {
        for (int j = pos; j <= n; j++) {
            if (X[i - 1] < a[j]) {
                X[i] = a[j];
                if (i > 1) {
                    String res = "";
                    for (int k = 1; k <= i; k++)
                        res += Integer.toString(X[k]) + " ";
                    ans.add(res);
                }
                Try(i + 1, j + 1);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        File f = new File("DAYSO.in");
        Scanner sc = new Scanner(f);
        n = sc.nextInt();
        for (int i = 1; i <= n; i++) 
            a[i] = sc.nextInt();
        Try(1, 1);
        Collections.sort(ans);
        for (String x : ans) System.out.println(x);
        sc.close();
    }
    // Biden
}
