import java.util.*;

class DaThuc {
    private int[] heso;
    public DaThuc() {
        this.heso = new int[10005];
    }
    public DaThuc(String s) {
        this.heso = cleanInput(s);
    }
    public int[] getHeso() {
        return heso;
    }
    public void setHeso(int[] heso) {
        this.heso = heso;
    }
    public int getIndex(int i) {
        return this.heso[i];
    }
    public void setIndex(int i, int val) {
        this.heso[i] = val;
    }
    public int[] cleanInput(String s) {
        int[] res = new int[10005];
        String[] parts = s.trim().split("\\s*\\+\\s*");
        for (int i = 0; i < parts.length; i++) {
            String[] word = parts[i].split("\\*x\\^");
            res[Integer.parseInt(word[1])] = Integer.parseInt(word[0]);
        }
        return res;
    }
    public DaThuc cong(DaThuc other) {
        DaThuc res = new DaThuc();
        for (int i = 0; i < 10001; i++) {
            if (heso[i] != 0 || other.getIndex(i) != 0) {
                res.setIndex(i, heso[i] + other.getIndex(i));
            }
        }
        return res;
    }
    @Override
    public String toString() {
        String res = new String();
        boolean flag = true;
        for (int i = 10000; i >= 0; i--) {
            if (heso[i] != 0){
                if (flag) {
                    flag = false;
                } else {
                    res += " + ";
                }
                res += heso[i] + "*x^" + i;
            }
        }
        return res;
    }
}

public class tongdathuc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        while(t-->0){
            DaThuc p = new DaThuc(sc.nextLine());
            DaThuc q = new DaThuc(sc.nextLine());
            DaThuc r = p.cong(q);
            System.out.println(r);
        }
        sc.close();
    }
    // Biden
}
