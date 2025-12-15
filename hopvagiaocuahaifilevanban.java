import java.util.*;
import java.io.*;

class WordSet {
    private Set<String> set;
    public WordSet() {
        this.set = new TreeSet<>();
    }
    public WordSet(String s) throws IOException {
        Scanner sc = new Scanner(new File(s));
        this.set = new TreeSet<>();
        while (sc.hasNext()) {
            set.add(sc.next().toLowerCase());
        }
        sc.close();
    }
    public WordSet union(WordSet o) {
        WordSet u = new WordSet();
        u.getSet().addAll(getSet());
        u.getSet().addAll(o.getSet());
        return u;
    }
    public WordSet intersection(WordSet o) {
        WordSet u = new WordSet();
        u.getSet().addAll(getSet());
        u.getSet().retainAll(o.getSet());
        return u;
    }
    public Set<String> getSet() {
        return set;
    }
    @Override
    public String toString() {
        String res = "";
        for (String x : set)
            res += x + " ";
        return res;
    }
}

public class hopvagiaocuahaifilevanban {
    public static void main(String[] args) throws IOException {
        WordSet s1 = new WordSet("DATA1.in");
        WordSet s2 = new WordSet("DATA2.in");
        System.out.println(s1.union(s2));
        System.out.println(s1.intersection(s2));
    }
    // Biden
}
