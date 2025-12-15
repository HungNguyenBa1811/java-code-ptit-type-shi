import java.util.*;

class HoBo {
    private String name, xl;
    private double tbc;
    private int rl;
    public HoBo(String name, double tbc, int rl) {
        this.name = name;
        this.tbc = tbc;
        this.rl = rl;
        this.xl = "KHONG";
    }
    public boolean isSetRank() {
        if (tbc >= 3.6 && rl >= 90) {
            xl = "XUATSAC";
            return true;
        }
        if (tbc >= 3.2 && rl >= 80) {
            xl = "GIOI";
            return true;
        }
        if (tbc >= 2.5 && rl >= 70) {
            xl = "KHA";
            return true;
        }
        return false;
    }
    public double getTbc() {
        return tbc;
    }
    @Override
    public String toString() {
        return String.format("%s: %s", name, xl);
    }
}

public class hocbongsinhvien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        ArrayList<HoBo> a = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a.add(new HoBo(sc.nextLine(), sc.nextDouble(), sc.nextInt()));
        }
        ArrayList<HoBo> b = new ArrayList<>(a);
        Collections.sort(b, (o1, o2) -> -Double.compare(o1.getTbc(), o2.getTbc()));
        int i = 0;
        while (m > 0 && i < n) {
            if (b.get(i).isSetRank()) {
                m--;
                int j = i + 1;
                while (j < n && b.get(j).getTbc() == b.get(i).getTbc()) {
                    b.get(j).isSetRank();
                    m--;
                    j++;
                }
                i = j;
            }
        }
        for (HoBo x : a) System.out.println(x);
        sc.close();
    }
    // Biden
}
