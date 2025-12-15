import java.util.*;

class WordSet {
    private Set<String> se;
    public WordSet() {
        this.se = new TreeSet<>();
    }
    public WordSet(String s) {
        this.se = stringToSet(s);
    }
    public Set<String> getSe() {
        return se;
    }
    public void setSe(Set<String> se) {
        this.se = se;
    }
    public Set<String> stringToSet(String s) {
        Set<String> res = new TreeSet<>();
        String w[] = s.trim().toLowerCase().split("\\s+");
        for (int i = 0; i < w.length; i++) {
            res.add(w[i]);
        }
        return res;
    }
    public WordSet union(WordSet o) {
        WordSet res = new WordSet();
        res.getSe().addAll(se);
        res.getSe().addAll(o.getSe());
        return res;
    }
    public WordSet intersection(WordSet o) {
        WordSet res = new WordSet();
        res.getSe().addAll(se);
        res.getSe().retainAll(o.getSe());
        return res;
    }
    @Override
    public String toString() {
        StringBuilder res = new StringBuilder();
        for(String x : se) {
            res.append(x);
            res.append(" ");
        }
        return res.toString();
    }
}

public class wordset2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        WordSet s1 = new WordSet(in.nextLine());
        WordSet s2 = new WordSet(in.nextLine());
        System.out.println(s1.union(s2));
        System.out.println(s1.intersection(s2));
        in.close();
    }
}
