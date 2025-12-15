import java.util.*;

class DienMay {
    private String ma, ten;
    private long sl, dongia, chietkhau, tong;
    public DienMay(String ma, String ten, long sl, long dongia, long chietkhau) {
        this.ma = ma;
        this.ten = ten;
        this.sl = sl;
        this.dongia = dongia;
        this.chietkhau = chietkhau;
        this.tong = dongia * sl - chietkhau;
    }
    public String getMa() {
        return ma;
    }
    public String getTen() {
        return ten;
    }
    public long getSl() {
        return sl;
    }
    public long getDongia() {
        return dongia;
    }
    public long getChietkhau() {
        return chietkhau;
    }
    public long getTong() {
        return tong;
    }
    @Override
    public String toString() {
        return ma + " " + ten + " " + sl + " " + dongia + " " + chietkhau + " " + tong;
    }
}

public class tinhtien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        DienMay[] a = new DienMay[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new DienMay(sc.nextLine(), sc.nextLine(), sc.nextLong(), sc.nextLong(), sc.nextLong());
        }
        Arrays.sort(a, (DienMay o1, DienMay o2) -> {
            return -Long.compare(o1.getTong(), o2.getTong());
        });
        for (int i = 0; i < n; i++)
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}