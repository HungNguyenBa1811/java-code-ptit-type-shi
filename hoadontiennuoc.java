import java.util.*;

class HD {
    private String ma, ten;
    private int cscu, csmoi, tong;
    private static int i = 1;
    public HD(String ten, int cscu, int csmoi) {
        this.ma = String.format("KH%02d", i++);
        this.ten = ten;
        this.cscu = cscu;
        this.csmoi = csmoi;
        this.tong = calcTong();
    }
    private int calcTong() {
        int cs = csmoi - cscu;
        if (cs > 100) return (int) Math.round((1.0 * (cs - 100) * 200 + 50 * 100 + 50 * 150) * 105 / 100);
        if (cs > 50) return (int) Math.round((1.0 * (cs - 50) * 150 + 50 * 100) * 103 / 100);
        return (int) Math.round(1.0 * cs * 100 * 102 / 100);
    }
    public int getTong() {
        return tong;
    }
    @Override
    public String toString() {
        return String.format("%s %s %d", ma, ten, tong);
    }
}

public class hoadontiennuoc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        HD[] a = new HD[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new HD(sc.nextLine(), sc.nextInt(), sc.nextInt());
        }
        Arrays.sort(a, (HD o1, HD o2) -> -Integer.compare(o1.getTong(), o2.getTong()));
        for (int i = 0; i < n; i++)
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
