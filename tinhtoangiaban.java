import java.util.*;

class MH {
    private String ma;
    private double sl, dongia, tienhang, thue, phivc, tongcp;
    public MH(String ma, double dongia, double sl) {
        this.ma = ma;
        this.dongia = dongia;
        this.sl = sl;
        resolver();
    }
    private void resolver() {
        this.tienhang = sl * dongia;
        String code = ma.substring(0, 1);
        String chungtu = ma.substring(3);
        switch (code.toUpperCase()) {
            case "T":
                this.thue = 0.29 * tienhang;
                this.phivc = 0.04 * tienhang;
                break;
            case "C":
                this.thue = 0.10 * tienhang;
                this.phivc = 0.03 * tienhang;
                break;
            case "D":
                this.thue = 0.08 * tienhang;
                this.phivc = 0.025 * tienhang;
                break;
            case "M":
                this.thue = 0.02 * tienhang;
                this.phivc = 0.005 * tienhang;
                break;
            default:
                return;
        }
        switch (chungtu.toUpperCase()) {
            case "C":
                this.thue -= 0.05 * thue;
                break;
            default:
                break;
        }
        this.tongcp = (tienhang + thue + phivc) * 1.2 / sl;
    }
    @Override
    public String toString() {
        return String.format("%s %.2f", ma, tongcp);
    }
}

public class tinhtoangiaban {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        MH[] a = new MH[n];
        for (int i = 0; i < n; i++)
            a[i] = new MH(sc.next(), sc.nextDouble(), sc.nextDouble());
        for (int i = 0; i < n; i++)
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
