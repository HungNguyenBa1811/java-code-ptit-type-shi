import java.io.*;
import java.util.*;

public class snttrongfilenhiphan {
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
        final int MAX = 10001;
        boolean[] isPrime = sieve(MAX);
        int[] dem = new int[MAX + 1];
        ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream("SONGUYEN.in")));
        @SuppressWarnings("unchecked")
        ArrayList<Integer> a = (ArrayList<Integer>) ois.readObject();
        for (int x : a) {
            if (x >= 2 && x <= MAX && isPrime[x]) {
                dem[x]++;
            }
        }

        for (int i = 2; i <= MAX; i++)
            if (dem[i] > 0)
                System.out.println(i + " " + dem[i]);

        ois.close();
    }
    // Biden
}
