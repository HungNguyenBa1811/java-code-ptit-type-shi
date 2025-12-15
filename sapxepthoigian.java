import java.util.*;

class TG {
    private int h, m, s;
    public TG(int h, int m, int s) {
        this.h = h;
        this.m = m;
        this.s = s;
    }
    public int getH() {
        return h;
    }
    public void setH(int h) {
        this.h = h;
    }
    public int getM() {
        return m;
    }
    public void setM(int m) {
        this.m = m;
    }
    public int getS() {
        return s;
    }
    public void setS(int s) {
        this.s = s;
    }

    @Override
    public String toString() {
        return String.format("%d %d %d", h, m, s);
    }
}

public class sapxepthoigian {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        TG[] a = new TG[n];
        for (int i = 0; i < n; i++)
            a[i] = new TG(sc.nextInt(), sc.nextInt(), sc.nextInt());
        Arrays.sort(a, (TG o1, TG o2) -> {
            if (o1.getH() == o2.getH()) {
                if (o1.getM() == o2.getM()) {
                    return Integer.compare(o1.getS(), o2.getS());
                }
                return Integer.compare(o1.getM(), o2.getM());
            }
            return Integer.compare(o1.getH(), o2.getH());
        });
        for (int i = 0; i < n; i++)
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
