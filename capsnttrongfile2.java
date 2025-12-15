import java.io.*;
import java.util.*;

public class capsnttrongfile2 {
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
        int[] kodem = new int[MAX + 1];
        ObjectInputStream ois1 = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA1.in")));
        ObjectInputStream ois2 = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA2.in")));
        @SuppressWarnings("unchecked")
        ArrayList<Integer> a = (ArrayList<Integer>) ois1.readObject();
        @SuppressWarnings("unchecked")
        ArrayList<Integer> b = (ArrayList<Integer>) ois2.readObject();
        for (int x : a) {
            if (x >= 2 && x < MAX && isPrime[x]) {
                dem[x]++;
            }
        }
        for (int x : b) {
            if (x >= 2 && x < MAX && isPrime[x]) {
                kodem[x]++;
            }
        }
        for (int i = 2; i < MAX / 2; i++)
            if (dem[i] > 0 && dem[MAX - i] > 0 && kodem[i] == 0 && kodem[MAX - i] == 0)
                System.out.println(i + " " + (MAX - i));

        ois1.close();
        ois2.close();
    }
    // Biden
}
