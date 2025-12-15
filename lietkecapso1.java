import java.util.*;
import java.io.*;

public class lietkecapso1 {
    public static void main(String[] args) throws Exception {
        ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA.in")));
        @SuppressWarnings("unchecked")
        ArrayList<Pair> a = (ArrayList<Pair>) ois.readObject();

        TreeSet<Pair> set = new TreeSet<>();
        for (Pair x : a) {
            if (x.getFirst() < x.getSecond()) {
                set.add(x);
            }
        }
        for (Pair x : set) {
            System.out.println(x);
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