import java.util.*;
import java.io.*;

class MH {
    private String ma, ten, dvi;
    @SuppressWarnings("unused")
    private double mua, ban, loi;
    private static int i = 1;
    public MH(String ten, String dvi, double mua, double ban) {
        this.ma = String.format("MH%02d", i++);
        this.ten = ten;
        this.dvi = dvi;
        this.mua = mua;
        this.ban = ban;
        this.loi = ban - mua;
    }
    public double getLoi() {
        return loi;
    }
    @Override
    public String toString() {
        return String.format("%s %s %s %.2f", ma, ten, dvi, loi);
    }
}

public class sapxepmathang {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("MATHANG.in"));
        int n = sc.nextInt();
        MH[] a = new MH[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new MH(sc.nextLine(), sc.nextLine(), sc.nextDouble(), sc.nextDouble());
        }
        Arrays.sort(a, (MH o1, MH o2) -> -Double.compare(o1.getLoi(), o2.getLoi()));
        for (int i = 0; i < n; i++)
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
