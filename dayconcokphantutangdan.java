import java.util.*;

public class dayconcokphantutangdan {
    static int n, k;
    static int[] X = new int[101];
    static boolean ok;
    static ArrayList<Integer> a = new ArrayList<>();
    static void ktao() {
        for (int i = 1; i <= k; i++) {
            X[i] = i;
        }
    }
    static void sinh() {
        int i = k;
        while (i >= 1 && X[i] == n - k + i) {
            --i;
        }
        if (i == 0)
            ok = false;
        else {
            X[i]++;
            for (int j = i + 1; j <= k; j++) {
                X[j] = X[j - 1] + 1;
            }
        }
    }
    static void cpy(int x) {
        a.add(x);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            n = sc.nextInt();
            k = sc.nextInt();
            Set<Integer> se = new TreeSet<>();
            for(int i = 0; i < n; i++){
                se.add(sc.nextInt());
            }
            n = se.size();
            se.forEach(x -> cpy(x));
            ok = true;
            ktao();
            while(ok){
                for(int i = 1; i <= k; i++){
                    System.out.print(a.get(X[i] - 1) + " ");
                }
                System.out.println();
                sinh();
            }
            a.clear();
        }
        sc.close();
    }
    // Biden
}
