import java.io.*;
import java.util.*;

public class sntlonnhattrongfile {
    public static boolean[] sieve(int n) {
        boolean[] isPrime = new boolean[n + 1];
        Arrays.fill(isPrime, 2, n + 1, true);
        for (int i = 2; i * i <= n; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= n; j += i) {
                    isPrime[j] = false;
                }
            }
        }
        return isPrime;
    }

    public static void main(String[] args) throws Exception {
        final int MAX = 1000000;
        boolean[] isPrime = sieve(MAX);
        int[] dem = new int[MAX + 1];
        ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA.in")));
        @SuppressWarnings("unchecked")
        ArrayList<Integer> a = (ArrayList<Integer>) ois.readObject();
        for (int x : a) {
            if (x >= 2 && x <= MAX && isPrime[x]) {
                dem[x]++;
            }
        }
        int cnt = 0;
        // Top 10 prime number
        for (int i = MAX; i >= 2; i--){
            if (dem[i] > 0) {
                System.out.println(i + " " + dem[i]);
                cnt++;
            }
            if (cnt == 10) break;
        }

        ois.close();
    }
    // Biden
}
