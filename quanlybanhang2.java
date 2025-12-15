import java.util.*;

class KH {
    private String ma, ten, gioitinh, ns, dc;
    private static int i = 1;
    public KH(String ten, String gioitinh, String ns, String dc) {
        this.ma = String.format("KH%03d", i++);
        this.ten = ten;
        this.gioitinh = gioitinh;
        this.ns = ns;
        this.dc = dc;
    }
    public String getMa() {
        return ma;
    }
    public String getTen() {
        return ten;
    }
    public String getGioitinh() {
        return gioitinh;
    }
    public String getNs() {
        return ns;
    }
    public String getDc() {
        return dc;
    }
    @Override
    public String toString() {
        return String.format("%s %s", ten, dc);
    }
}

class MH {
    private String ma, ten, dvi;
    private long mua, ban, loinhuan;
    private static int i = 1;
    public MH(String ten, String dvi, long mua, long ban) {
        this.ma = String.format("MH%03d", i++);
        this.ten = ten;
        this.dvi = dvi;
        this.mua = mua;
        this.ban = ban;
        this.loinhuan = ban - mua;
    }
    public String getMa() {
        return ma;
    }
    public String getTen() {
        return ten;
    }
    public String getDvi() {
        return dvi;
    }
    public long getMua() {
        return mua;
    }
    public long getBan() {
        return ban;
    }
    public long getLoinhuan() {
        return loinhuan;
    }
    @Override
    public String toString() {
        return String.format("%s", ten);
    }
}

class HD {
    private String ma;
    private KH khachhang;
    private MH mathang;
    private long sl, ttien, loinhuan;
    private static int i = 1;
    public HD(long sl) {
        this.ma = String.format("HD%03d", i++);
        this.sl = sl;
    }
    public void setKhachhang(KH khachhang) {
        this.khachhang = khachhang;
    }
    public void setMathang(MH mathang) {
        this.mathang = mathang;
        this.ttien = sl * mathang.getBan();
        this.loinhuan = sl * mathang.getLoinhuan();
    }
    public long getLoinhuan() {
        return loinhuan;
    }
    @Override
    public String toString() {
        return String.format("%s %s %s %d %d %d", ma, khachhang, mathang, sl, ttien, loinhuan);
    }
}

public class quanlybanhang2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        ArrayList<KH> a = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            a.add(new KH(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine()));
        }
        int m = sc.nextInt();
        ArrayList<MH> b = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            sc.nextLine();
            b.add(new MH(sc.nextLine(), sc.nextLine(), sc.nextLong(), sc.nextLong()));
        }
        int k = sc.nextInt();
        HD[] c = new HD[k];
        for (int i = 0; i < k; i++) {
            String maKH = sc.next();
            String maMH = sc.next();
            c[i] = new HD(sc.nextLong());
            for (KH x : a) {
                if (x.getMa().equals(maKH)) {
                    c[i].setKhachhang(x);
                    break;
                }
            }
            for (MH x : b) {
                if (x.getMa().equals(maMH)) {
                    c[i].setMathang(x);
                    break;
                }
            }
        }
        Arrays.sort(c, (HD o1, HD o2) -> {
            return -Long.compare(o1.getLoinhuan(), o2.getLoinhuan());
        });
        for (int i = 0; i < k; i++)
            System.out.println(c[i]);
        sc.close();
    }
    // Biden
}