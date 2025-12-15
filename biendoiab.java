import java.util.Scanner;

public class biendoiab {
    public static void solve(String a, int n) {
        int res = 0, ok = 1, cnt = 0;

        for (int i = n - 1; i >= 0; i--) {
            if (ok == 1) {
                if (a.charAt(i) == 'B') {
                    ++cnt;
                } else {
                    if (cnt == 1) {
                        ++res;
                    } else if (cnt > 1) {
                        ++res;
                        ok = 0;
                        ++i;
                    }
                    cnt = 0;
                }
            } else {
                if (a.charAt(i) == 'A') {
                    ++cnt;
                } else {
                    if (cnt == 1) {
                        ++res;
                    } else if (cnt > 1) {
                        ++res;
                        ok = 1;
                        ++i;
                    }
                    cnt = 0;
                }
            }
        }
        if (cnt > 0) ++res;

        System.out.print(res);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        solve(s, s.length());
        sc.close();
    }
    // Biden
}