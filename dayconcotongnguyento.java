import java.util.*;

public class dayconcotongnguyento {
    public static int n;
    public static int[] a;
    public static int[] nt = new int[2005];
    public static String s = "";
    public static ArrayList<String> res = new ArrayList<String>();

    public static void Try(int i, int sum) {
        if (i >= n)
            return;
        if (nt[sum] == 0) {
            res.add(s);
        }
        for (int j = i + 1; j < n; j++) {
            String tmp = s;
            s += a[j] + " ";
            Try(j, sum + a[j]);
            s = tmp;
        }
    }

    public static void sieve() {
        nt[0] = 1;
        nt[1] = 1;
        for (int i = 2; i < 2005; i++) {
            if (nt[i] == 0)
                for (int j = i * i; j < 2005; j += i)
                    nt[j] = 1;
        }
    }

    public static void main(String[] args) {
        sieve();
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            n = sc.nextInt();
            a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            Arrays.sort(a);
            for (int l = 0, r = a.length - 1; l < r; l++, r--) {
                int tmp = a[l];
                a[l] = a[r];
                a[r] = tmp;
            }
            Try(-1, 0);

            Comparator<String> cmp = new Comparator<String>() {
                @Override
                public int compare(String s1, String s2) {
                    String[] a = s1.split(" ");
                    String[] b = s2.split(" ");
                    for (int i = 0; i < a.length && i < b.length; i++)
                        if (Integer.parseInt(a[i]) != Integer.parseInt(b[i]))
                            return Integer.parseInt(a[i]) - Integer.parseInt(b[i]);
                    return a.length - b.length;
                }
            };
            Collections.sort(res, cmp);
            for (String i : res) {
                System.out.println(i);
            }
            res.clear();
        }
        sc.close();
    }
    // Biden
}
