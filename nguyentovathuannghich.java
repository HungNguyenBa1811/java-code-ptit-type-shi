import java.io.*;
import java.util.*;

public class nguyentovathuannghich {
    public static boolean[] sieve(int n) {
        boolean[] isPrime = new boolean[n + 1];
        Arrays.fill(isPrime, 2, n + 1, true);
        for (int i = 2; i * i <= n; i++)
            if (isPrime[i])
                for (int j = i * i; j <= n; j += i)
                    isPrime[j] = false;
        return isPrime;
    }

    public static boolean check(int n) {
        StringBuilder s = new StringBuilder(String.valueOf(n));
        return s.toString().equals(s.reverse().toString());
    }

    public static void main(String[] args) throws Exception {
        final int MAX = 10001;
        boolean[] isPrime = sieve(MAX);
        int[] dem1 = new int[MAX + 1];
        int[] dem2 = new int[MAX + 1];
        ObjectInputStream ois1 = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA1.in")));
        ObjectInputStream ois2 = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA2.in")));
        @SuppressWarnings("unchecked")
        ArrayList<Integer> a = (ArrayList<Integer>) ois1.readObject();
        @SuppressWarnings("unchecked")
        ArrayList<Integer> b = (ArrayList<Integer>) ois2.readObject();
        for (int x : a) 
            if (x >= 2 && x <= MAX && isPrime[x] && check(x)) 
                dem1[x]++;
        for (int x : b) 
            if (x >= 2 && x <= MAX && isPrime[x] && check(x)) 
                dem2[x]++;
        for (int i = 2; i <= MAX; i++)
            if (dem1[i] > 0 && dem2[i] > 0)
                System.out.println(i + " " + dem1[i] + " " + dem2[i]);
        ois1.close();
        ois2.close();
    }
    // Biden
}
