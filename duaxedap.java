import java.util.*;

class Cuaro {
    private String ma, ten, dvi, tgian, tgian_sort;
    private int vtb;
    public Cuaro(String ten, String dvi, String tgian) {
        this.ten = ten;
        this.dvi = dvi;
        this.tgian = tgian;
        this.ma = calcMa();
        this.tgian_sort = calcTgian();
        this.vtb = calcVtb();
    }
    private String calcMa() {
        String[] w1 = dvi.toUpperCase().split("\\s+");
        String[] w2 = ten.toUpperCase().split("\\s+");
        String res = new String();
        for (int i = 0; i < w1.length; i++) res += w1[i].charAt(0);
        for (int i = 0; i < w2.length; i++) res += w2[i].charAt(0);
        return res;
    }
    private String calcTgian() {
        String[] w = tgian.split(":");
        return String.format("%02d:%02d", Integer.parseInt(w[0]), Integer.parseInt(w[1]));
    }
    private int calcVtb() {
        String[] w = tgian.split(":");
        double t = 1.0 * (Integer.parseInt(w[0]) * 60 + Integer.parseInt(w[1]) - 360) / 60;
        return (int) Math.round(120.0 / t);
    }
    public String getTgian_sort() {
        return tgian_sort;
    }
    @Override
    public String toString() {
        return String.format("%s %s %s %d Km/h", ma, ten, dvi, vtb);
    }
}

public class duaxedap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        Cuaro[] a = new Cuaro[n];
        for (int i = 0; i < n; i++)
            a[i] = new Cuaro(sc.nextLine(), sc.nextLine(), sc.nextLine());
        Arrays.sort(a, (Cuaro o1, Cuaro o2) -> {
            return o1.getTgian_sort().compareTo(o2.getTgian_sort());
        });
        for (int i = 0; i < n; i++)
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
