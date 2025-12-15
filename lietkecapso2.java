import java.util.*;
import java.io.*;

public class lietkecapso2 {
    public static int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
    public static void main(String[] args) throws Exception {
        ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA.in")));
        @SuppressWarnings("unchecked")
        ArrayList<Pair> a = (ArrayList<Pair>) ois.readObject();
        Collections.sort(a);
        for (Pair i : a) {
            if (i.getFirst() < i.getSecond() && gcd(i.getFirst(), i.getSecond()) == 1) {
                System.out.println(i);
            }
        }
        ois.close();
    }
    // Biden
}

class Pair implements Serializable, Comparable<Pair> {
    private int first, second;

    public Pair(int first, int second) {
        this.first = first;
        this.second = second;
    }

    public int getFirst() {
        return first;
    }

    public int getSecond() {
        return second;
    }

    public int compareTo(Pair o) {
        return this.first - o.first;
    }

    public String toString() {
        return "(" + first + ", " + second + ")";
    }
}