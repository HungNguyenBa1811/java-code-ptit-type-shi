import java.util.*;
import java.io.*;

class IntSet {
    private Set<Integer> se;
    public IntSet() {
        this.se = new TreeSet<>();
    }
    public IntSet(int[] a) {
        this.se = createSet(a);
    }
    public Set<Integer> createSet (int[] a) {
        TreeSet<Integer> se = new TreeSet<>();
        for (int x : a) {
            se.add(x);
        }
        return se;
    }
    public Set<Integer> getSe() {
        return se;
    }
    public void setSe(Set<Integer> se) {
        this.se = se;
    }
    public IntSet intersection(IntSet o) {
        IntSet res = new IntSet();
        res.getSe().addAll(se);
        res.getSe().retainAll(o.getSe());
        return res;
    }
    @Override
    public String toString() {
        StringBuilder res = new StringBuilder();
        for(int x : se) {
            res.append(x);
            res.append(" ");
        }
        return res.toString().trim();
    }
}

public class lopintset2 {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("DATA.in"));
        int n = sc.nextInt(), m = sc.nextInt(), a[] = new int[n], b[] = new int[m];
        for(int i = 0; i<n; i++) a[i] = sc.nextInt();
        for(int i = 0; i<m; i++) b[i] = sc.nextInt();
        IntSet s1 = new IntSet(a);
        IntSet s2 = new IntSet(b);
        IntSet s3 = s1.intersection(s2);
        System.out.println(s3);
        sc.close();
    }
    // Biden
}
